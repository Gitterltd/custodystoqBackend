package com.muchallen.stoq.services;

import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.JWTVerifyException;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.JsonNode;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;
import com.auth0.jwt.internal.org.apache.commons.codec.binary.Base64;
import com.muchallen.stoq.elements.ResetPasswordObject;
import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.elements.RestResponseReportsObjects;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.repositories.RolesRepository;
import com.muchallen.stoq.repositories.UsersRepository;
import com.muchallen.stoq.utils.Lg;
import com.muchallen.stoq.utils.LoginLdapUtl;
import com.muchallen.stoq.utils.LoginResponse;
import com.muchallen.stoq.utils.Mailer;
import com.muchallen.stoq.utils.TokenClass;
import com.muchallen.stoq.utils.UserLogin;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.Date;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class UsersService {

	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	@Autowired
	private UsersRepository usersRepository;

	/**
	 * Verifies a login attempt against the stored password, handling legacy formats.
	 * If the stored password is not yet a BCrypt hash (plaintext or Base64 from old system),
	 * it verifies using the old method and transparently re-hashes with BCrypt.
	 * Returns true if the password matches, false otherwise.
	 */
	private boolean verifyAndMigratePassword(String rawPassword, Users usr) {
		String stored = usr.getUsrPass();
		if (stored == null) return false;

		// BCrypt hashes always start with $2a$ or $2b$
		if (stored.startsWith("$2")) {
			return this.passwordEncoder.matches(rawPassword, stored);
		}

		// Legacy: try plaintext match
		boolean matched = stored.equals(rawPassword);

		// Legacy: try Base64-encoded match
		if (!matched) {
			try {
				String decoded = new String(Base64.decodeBase64(stored), "UTF-8");
				matched = decoded.equals(rawPassword);
			} catch (Exception ignored) {}
		}

		if (matched) {
			// Upgrade to BCrypt on successful legacy login
			usr.setUsrPass(this.passwordEncoder.encode(rawPassword));
			this.usersRepository.save(usr);
		}
		return matched;
	}

	@Autowired
	private RolesRepository roleRepositoty;

	public LoginResponse userLogin(UserLogin request) {
		LoginResponse resp = new LoginResponse();
		resp.setLoginMessage("System error");
		resp.setLoginStatus(false);
		Users usr = this.usersRepository.findByUsrEmail(request.getUsrEmail().trim());
		System.out.println("Username================================" + request.getUsrEmail());
		if (usr == null) {
			resp.setLoginMessage("Invalid login credentials");
			resp.setLoginStatus(false);
			resp.setSessID("");
			resp.setNames("");
		} else if (usr.getSessionExpiry() == null) {
			try {
				String pswd = request.getPassword();
				if (((
						(usr.getUsrStatus()==4) ? 1 : 0)
						| ((usr.getUsrStatus()==1) ? 1 : 0)) != 0) {
					if (verifyAndMigratePassword(pswd, usr)) {
						resp.setLoginMessage("Successful login credentials");
						resp.setLoginStatus(true);
						resp.setUserID(usr.getUsrCode());
						resp.setUsr_status(usr.getUsrStatus());
						LoginLdapUtl utl = new LoginLdapUtl();
						TokenClass tokenObj = utl.generateToken(usr);
						resp.setSessID(tokenObj.getToken());
						usr.setUsrAuthSalt(tokenObj.getAuthSalt());
						resp.setUsr_email(request.getUsrEmail().trim());
						Users user = new Users();
						user.setUsrCode(usr.getUsrCode());
						String[] rol = this.roleRepositoty.findRoles(user);
						resp.setPermissions(rol);
						Calendar now = Calendar.getInstance();
						now.add(12, 30);
						Calendar calendar = Calendar.getInstance();
						Date now1 = (Date) calendar.getTime();
						usr.setSessionExpiry(now1);
						resp.setLoginMessage("Success");
						usr.setUsrLastLogin(Calendar.getInstance().getTime());
						resp.setNames(usr.getUsrName().toUpperCase());
						this.usersRepository.save(usr);
					} else {
						resp.setLoginMessage("Invalid login credentials");
					}
				} else {
					resp.setLoginMessage("User has not been authorized");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else if (usr.getSessionExpiry() != null) {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(usr.getSessionExpiry());
			Calendar x = calendar;
			Calendar y = Calendar.getInstance();
			if (x.after(y)) {
				resp.setLoginMessage("User already logged in");
				resp.setLoginStatus(false);
			} else if (y.after(x)) {
				try {
					String pswd = request.getPassword();
					if ((((usr.getUsrStatus()==4) ? 1 : 0)
							| ((usr.getUsrStatus()==1) ? 1 : 0)) != 0) {
						if (verifyAndMigratePassword(pswd, usr)) {
							resp.setLoginMessage("Successful login credentials");
							resp.setLoginStatus(true);
							resp.setUserID(usr.getUsrCode());
							resp.setUsr_status(usr.getUsrStatus());
							System.out.println("status >>>> " +usr.getUsrStatus());
							LoginLdapUtl utl = new LoginLdapUtl();
							TokenClass tokenObj = utl.generateToken(usr);
							resp.setSessID(tokenObj.getToken());
							usr.setUsrAuthSalt(tokenObj.getAuthSalt());
							resp.setUsr_email(request.getUsrEmail().trim());
							Calendar now1 = Calendar.getInstance();
							now1.add(12, 30);
							usr.setSessionExpiry(now1.getTime());
							resp.setLoginMessage("Success");
							usr.setUsrLastLogin(Calendar.getInstance().getTime());
							resp.setNames(usr.getUsrName().toUpperCase());
							this.usersRepository.save(usr);
						} else {
							resp.setLoginMessage("Invalid login credentials");
						}
					} else {
						resp.setLoginMessage("User has not been authorized");
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return resp;
	}

	public LoginResponse logout(RestRequestObject req) {
		LoginResponse resp = new LoginResponse();
		try {
			String[] tks = StringUtils.split(req.getToken(), ".");
			String username = decodeAndParse(tks[1]).get("username").asText();
			Users usr = this.usersRepository.findByUsrEmail(username.trim());
			System.out.println(usr.toString());
			usr.setUsrAuthSalt(null);
			usr.setSessionExpiry(null);
			this.usersRepository.save(usr);
			resp.setLoginMessage("Logout Successful");
			resp.setLoginStatus(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			resp.setLoginStatus(false);
			resp.setLoginMessage("Error on logout");
		}
		return resp;
	}

	public JsonNode decodeAndParse(String b64String) throws IOException {
		ObjectMapper mapper = new ObjectMapper();
		String jsonString = new String(Base64.decodeBase64(b64String), "UTF-8");
		JsonNode jwtHeader = (JsonNode) mapper.readValue(jsonString, JsonNode.class);
		return jwtHeader;
	}

	public RestResponseObject authorize(String token, String action) {
		RestResponseObject obj = new RestResponseObject();
		obj.setRequestStatus(false);
		try {
			String[] tks = StringUtils.split(token, ".");
			String username = decodeAndParse(tks[1]).get("username").asText().trim();
			System.out.println(" Authorize method >>>>>>>>>>>>> "+username);
			Users user = this.usersRepository.findByUsrEmail(username.trim());
			Map<String, Object> decodedPayload = (new JWTVerifier(user.getUsrAuthSalt())).verify(token);
			if (Calendar.getInstance().after(user.getSessionExpiry())) {
				obj.setMessage("Your session timed out");
				Lg.storeLog("Session timed out for:" + username);
			} else {
				Calendar expTime = Calendar.getInstance();
				expTime.add(12, 30);
				user.setSessionExpiry(expTime.getTime());
				Users usr = (Users) this.usersRepository.save(user);
				System.out.println("Authorise method SAVE >>>>>>>>>>> "+usr.getUsrName());
				obj.setPayload(usr);
				obj.setMessage("Ok");
				obj.setRequestStatus(true);
				Lg.storeLog("------------------" + user.getUsrName() + " is very ok------------------");
			}
		} catch (SignatureException signatureException) {
			Lg.storeLog(signatureException.getLocalizedMessage());
			obj.setMessage("Invalid signature");
		} catch (IllegalStateException illegalStateException) {
			obj.setMessage("Invalid Token!");
			Lg.storeLog(illegalStateException.getLocalizedMessage());
		} catch (IOException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		} catch (InvalidKeyException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		} catch (JWTVerifyException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		} catch (NoSuchAlgorithmException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		}
		return obj;
	}

	public Users getEmail(String token, String action) {
		Users user = null ;
		try {
			String[] tks = StringUtils.split(token, ".");
			String username = decodeAndParse(tks[1]).get("username").asText().trim();
			System.out.println(" mail method >>>>>>>>>>>>> "+username);
			 user = this.usersRepository.findByUsrEmail(username.trim());

		} catch (Exception ex) {
			Lg.storeLog(ex.getLocalizedMessage());

		}
		return user;
	}


	public RestResponseReportsObjects permit(String token, String action) {
		RestResponseReportsObjects obj = new RestResponseReportsObjects();
		obj.setRequestStatus(false);
		try {
			String[] tks = StringUtils.split(token, ".");
			String username = decodeAndParse(tks[1]).get("username").asText().trim();
			Users user = this.usersRepository.findByUsrEmail(username.trim());
			Map<String, Object> decodedPayload = (new JWTVerifier(user.getUsrAuthSalt())).verify(token);
			if (Calendar.getInstance().after(user.getSessionExpiry())) {
				obj.setMessage("Your session timed out");
				Lg.storeLog("Session timed out for:" + username);
			} else {
				Calendar expTime = Calendar.getInstance();
				expTime.add(12, 30);
				user.setSessionExpiry(expTime.getTime());
				Users usr = (Users) this.usersRepository.save(user);
				obj.setPayload(usr);
				obj.setMessage("Ok");
				obj.setRequestStatus(true);
				Lg.storeLog("------------------" + user.getUsrName() + " is very ok------------------");
			}
		} catch (SignatureException signatureException) {
			Lg.storeLog(signatureException.getLocalizedMessage());
			obj.setMessage("Invalid signature");
		} catch (IllegalStateException illegalStateException) {
			obj.setMessage("Invalid Token!");
			Lg.storeLog(illegalStateException.getLocalizedMessage());
		} catch (IOException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		} catch (InvalidKeyException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		} catch (JWTVerifyException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		} catch (NoSuchAlgorithmException e) {
			obj.setMessage("Invalid token");
			Lg.storeLog(e.getLocalizedMessage());
		}
		return obj;
	}

	public RestResponseObject create(Users req) {
		Users user = new Users();
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating user");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			user.setUsrName(req.getUsrName().trim());
			user.setUsrEmail(req.getUsrEmail().trim());
			user.setUsrPass(this.passwordEncoder.encode(req.getUsrPass()));
			user.setUsrStatus(2);
			user.setUsrCdate(Calendar.getInstance().getTime());
			user.setUsrMdate(Calendar.getInstance().getTime());
			user.setUsrInputter(req.getUsrInputter());
			user.setUsrDate(Calendar.getInstance().getTime());
			Users createdUser = (Users) this.usersRepository.save(user);
			resp.setMessage("Success");
			resp.setPayload(createdUser);
			resp.setRequestStatus(true);
		} catch (Exception er) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(er.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	private void sendMail(String email, String tempPassword) {
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
				.getRequest();
		String url = request.getScheme() + "://" + request.getServerName() + "/IPO";
		String subject = "IPO Admin Credentials";
		String content = "<h1>Greetings, </h1><p>Welcome To ERP MANAGEMENT Portal. These are your login credentials: <br><strong>Email: </strong>"
				+ email + "<br/><strong>Password: </strong>" + tempPassword + "<br/>Please Visit " + url
				+ " to get started.</p>";
		Mailer mailer = new Mailer(email, subject, content);
		mailer.send();
	}

	public ResetPasswordObject forgot(ResetPasswordObject req) {
		ResetPasswordObject resp = new ResetPasswordObject();
		resp.setMessage("Error resetting password");
		Users usr = this.usersRepository.findByUsrEmail(req.getUsrEmail().trim());
		System.out.println("UserCode================================" + req.getUsrEmail());
		if (usr == null) {
			resp.setMessage("Error user does't exist");
			resp.setStatus(false);
		} else if (usr.getUsrStatus()==1) {
			System.out.println("Status======" + usr.getUsrStatus());
			try {
				String tempPassword = RandomStringUtils.randomAlphanumeric(8);
				usr.setUsrPass(this.passwordEncoder.encode(tempPassword));
				usr.setUsrLastPassChange(Calendar.getInstance().getTime());
				usr.setUsrStatus(4);
				usr.setUsrAuthSalt(null);
				usr.setSessionExpiry(null);
				this.usersRepository.save(usr);
				sendMail(usr.getUsrEmail().trim(), tempPassword);
				resp.setMessage("Password Reset Successful");
				resp.setStatus(true);
			} catch (Exception e) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(e.toString());
				resp.setStatus(true);
			}
		} else {
			resp.setMessage("Password Reset Failure for an Inactive User");
			resp.setStatus(false);
		}
		return resp;
	}

	public ResetPasswordObject reset(ResetPasswordObject req) {
		ResetPasswordObject resp = new ResetPasswordObject();
		resp.setMessage("Error resetting password");
		Users usr = this.usersRepository.findByUsrEmail(req.getUsrEmail().trim());
		System.out.println("UserCode================================" + req.getUsrEmail());
		if (usr == null) {
			resp.setMessage("Error user does't exist");
			resp.setStatus(false);
		} else if (usr.getUsrStatus()==4) {
			System.out.println("Status======" + usr.getUsrStatus());
			try {
				usr.setUsrPass(this.passwordEncoder.encode(req.getUsr_password()));
				usr.setUsrLastPassChange(Calendar.getInstance().getTime());
				usr.setUsrStatus(1);
				usr.setUsrAuthSalt(null);
				usr.setSessionExpiry(null);
				this.usersRepository.save(usr);
				resp.setMessage("Password Reset Successful");
				resp.setStatus(true);
			} catch (Exception e) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(e.toString());
				resp.setStatus(true);
			}
		} else if (usr.getUsrStatus()==1) {
			System.out.println("Status======" + usr.getUsrStatus());
			try {
				String tempPassword = RandomStringUtils.randomAlphanumeric(8);
				usr.setUsrPass(this.passwordEncoder.encode(tempPassword));
				usr.setUsrLastPassChange(Calendar.getInstance().getTime());
				usr.setUsrStatus(4);
				usr.setUsrAuthSalt(null);
				usr.setSessionExpiry(null);
				this.usersRepository.save(usr);
				sendMail(req.getUsrEmail().trim(), tempPassword);
				resp.setMessage("Password Reset Successful");
				resp.setStatus(true);
			} catch (Exception e) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(e.toString());
				resp.setStatus(true);
			}
		} else {
			resp.setMessage("Password Reset Failure for an Inactive User");
			resp.setStatus(false);
		}
		return resp;
	}

	public RestResponseObject listUsers(Users req, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			if (req.getUsrEmail() == null) {
				resp.setPayload(this.usersRepository.findAll(pageable));
				resp.setRequestStatus(true);
				resp.setMessage("Success");
			} else {
				resp.setPayload(this.usersRepository.findSpecific(req , pageable));
				resp.setRequestStatus(true);
				resp.setMessage("Success");
			}
		} catch (Exception exception) {
		}
		return resp;
	}

	public RestResponseObject approve(RestRequestObject<Users[]> req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Users r : (Users[]) req.getObject()) {
			System.out.println(" UsersService >>>>>> "+r.getUsrCode());
			System.out.println(" UsersService >>>>>> "+r.getUsrName());

			Users usr = this.usersRepository.findByUsrCode(r.getUsrCode());
			if (usr == null) {
				resp.setMessage("User not found");
				resp.setRequestStatus(true);
			} else if (usr.getUsrStatus()==2) {
				try {
					String tempPassword = RandomStringUtils.randomAlphanumeric(8);
					usr.setUsrStatus(4);
					usr.setUsrAuthoriser(r.getUsrAuthoriser());
					usr.setUsrMdate(Calendar.getInstance().getTime());
					usr.setUsrPass(this.passwordEncoder.encode(tempPassword));
					resp.setMessage("User Approval Successfull");
					resp.setRequestStatus(true);
					this.usersRepository.save(usr);
					sendMail(usr.getUsrEmail().trim(), tempPassword);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("User has not been marked for approval");
			}
		}
		return resp;
	}

	public RestResponseObject reject(RestRequestObject<Users[]> req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Users r : (Users[]) req.getObject()) {
			Users usr = this.usersRepository.findByUsrCode(r.getUsrCode());
			if (usr == null) {
				resp.setMessage("User not found");
				resp.setRequestStatus(true);
			} else if (usr.getUsrStatus()==2) {
				try {
					usr.setUsrStatus(3);
					usr.setUsrInputter(r.getUsrAuthoriser());
					usr.setUsrMdate(Calendar.getInstance().getTime());
					resp.setMessage("User Rejection Successfull");
					resp.setRequestStatus(true);
					this.usersRepository.save(usr);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("Cannot reject");
			}
		}
		return resp;
	}

	public RestResponseObject edit(Users req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Users usr = this.usersRepository.findByUsrCode(req.getUsrCode());
		System.out.println("User code entring=============" + req.getUsrCode());
		if (usr == null) {
			resp.setMessage("User not found");
			resp.setRequestStatus(true);
		} else if ((((usr.getUsrStatus()==1) ? 1 : 0)
				| ((usr.getUsrStatus()==0) ? 1 : 0)) != 0) {
			try {

				usr.setUsrAuthoriser(req.getUsrAuthoriser());
				usr.setUsrEmail(req.getUsrEmail().trim());
				usr.setUsrMdate(Calendar.getInstance().getTime());
				usr.setUsrName(req.getUsrName().trim());
				usr.setUsrStatus(req.getUsrStatus());
				this.usersRepository.save(usr);
				resp.setMessage(" User Edit Successfull ");
				resp.setPayload(usr);
				resp.setRequestStatus(true);
			} catch (Exception e) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(e.toString());
				resp.setRequestStatus(true);
			}
		} else {
			resp.setMessage("User is Inactive");
		}
		return resp;
	}

	public RestResponseObject search(Users req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Users usr = this.usersRepository.findByUsrEmail(req.getUsrEmail().trim());
		if (usr == null) {
			resp.setMessage("User not found");
			resp.setRequestStatus(true);
		} else {
			resp.setMessage("User found");
			resp.setPayload(usr);
			resp.setRequestStatus(true);
		}
		return resp;
	}
}
