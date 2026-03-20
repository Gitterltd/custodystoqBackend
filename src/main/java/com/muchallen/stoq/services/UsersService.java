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
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class UsersService {
	String userEmail;

	String password;

	String userName;

	@Autowired
	private UsersRepository usersRepository;

	@Autowired
	private RolesRepository roleRepositoty;
	

//	@Autowired
//	private SystemParamsRepository sysParamRepository;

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
			///here........
		} else if (usr.getSessionExpiry() == null) {
			try {
				//this.password = new String(Base64.decodeBase64(usr.getUsrPass()), "UTF-8");
				this.password = usr.getUsrPass();
				//nww
				String pswd = request.getPassword();
				if (((
						(usr.getUsrStatus()==4) ? 1 : 0)
						| ((usr.getUsrStatus()==1) ? 1 : 0)) != 0) {
					if (this.password.equals(pswd)) {
						resp.setLoginMessage("Successful login credentials");
						resp.setLoginStatus(true);
						resp.setUserID(usr.getUsrCode());
						resp.setUsr_status(usr.getUsrStatus());
						LoginLdapUtl utl = new LoginLdapUtl();
						TokenClass tokenObj = utl.generateToken(usr);
						resp.setSessID(tokenObj.getToken());
						usr.setUsrAuthSalt(tokenObj.getAuthSalt());
						resp.setUsr_email(request.getUsrEmail().trim());
//						resp.setBatCode(usr.getUsrBrkCode());
						Users user = new Users();
						user.setUsrCode(usr.getUsrCode());
						String[] rol = this.roleRepositoty.findRoles(user);
						resp.setPermissions(rol);
//						SystemParameters params = this.sysParamRepository.findByParamName("SharePrice".trim());
//						int share_price = Integer.parseInt(params.getParamValue1());
//						resp.setSharePrice(share_price);
						Calendar now = Calendar.getInstance();
						now.add(12, 30);
						Calendar calendar = Calendar.getInstance();
						Date now1 = (Date) calendar.getTime();
//						Timestamp currentTimestamp = new java.sql.Timestamp(now1.getTime());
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
			} 
//			catch (UnsupportedEncodingException e) {
//				e.printStackTrace();
//			}
			catch (Exception e) {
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
					//this.password = new String(Base64.decodeBase64(usr.getUsrPass()), "UTF-8");
					this.password = usr.getUsrPass();
					String pswd = request.getPassword();
					if ((((usr.getUsrStatus()==4) ? 1 : 0)
							| ((usr.getUsrStatus()==1) ? 1 : 0)) != 0) {
						if (this.password.equals(pswd)) {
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
//							resp.setBatCode(usr.getUsrBrkCode());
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
				} 
//				catch (UnsupportedEncodingException e) {
//					e.printStackTrace();
//				} 
				catch (Exception e) {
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
//			return user;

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
			//this.password = RandomStringUtils.randomAlphanumeric(8);
			//user.setUsrPass(new String(Base64.encodeBase64(this.password.getBytes()), "UTF-8"));
			//this.password = "faida";
			user.setUsrPass(req.getUsrPass());
//			user.setUsrBrkCode(req.getUsrBrkCode());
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

	private void sendMail() {
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
				.getRequest();
		String url = request.getScheme() + "://" + request.getServerName() + "/IPO";
		String subject = "IPO Admin Credentials";
		String content = "<h1>Greetings, </h1><p>Welcome To ERP MANAGEMENT Portal. These are your login credentials: <br><strong>Email: </strong>"
				+ this.userEmail + "<br/><strong>Password: </strong>" + this.password + "<br/>Please Visit " + url
				+ " to get started.</p>";
		Mailer mailer = new Mailer(this.userEmail, subject, content);
		mailer.send();
		// ExecutorService executor = Executors.newFixedThreadPool(1);
		// executor.execute((Runnable)new Object(this, mailer));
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
				this.password = RandomStringUtils.randomAlphanumeric(8);
				usr.setUsrPass(new String(Base64.encodeBase64(this.password.getBytes()), "UTF-8"));
				usr.setUsrLastPassChange(Calendar.getInstance().getTime());
				usr.setUsrStatus(4);
				usr.setUsrAuthSalt(null);
				usr.setSessionExpiry(null);
				sendMail();
				this.usersRepository.save(usr);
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
				usr.setUsrPass(new String(Base64.encodeBase64(req.getUsr_password().getBytes()), "UTF-8"));
				usr.setUsrLastPassChange(Calendar.getInstance().getTime());
				usr.setUsrStatus(1);
				usr.setUsrAuthSalt(null);
				usr.setSessionExpiry(null);
				this.password = req.getUsr_password().trim();
				this.userEmail = req.getUsrEmail().trim();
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
				this.password = RandomStringUtils.randomAlphanumeric(8);
				usr.setUsrPass(new String(Base64.encodeBase64(this.password.getBytes()), "UTF-8"));
				usr.setUsrLastPassChange(Calendar.getInstance().getTime());
				usr.setUsrStatus(4);
				usr.setUsrAuthSalt(null);
				usr.setSessionExpiry(null);
				this.userEmail = req.getUsrEmail().trim();
				sendMail();
				this.usersRepository.save(usr);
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
	
	/*public RestResponseObject listBranchUsers(Branch req, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			
			resp.setPayload(this.usersRepository.findSpecificBranch(req , pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Successful User Edit ");

//			}
		} catch (Exception exception) {
		}
		return resp;
	}*/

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
					usr.setUsrStatus(4);
					usr.setUsrAuthoriser(r.getUsrAuthoriser());
					usr.setUsrMdate(Calendar.getInstance().getTime());
					this.userEmail = usr.getUsrEmail().trim();
					this.password = new String(Base64.decodeBase64(usr.getUsrPass()), "UTF-8");
					usr.setUsrPass(new String(Base64.encodeBase64(this.password.getBytes()), "UTF-8"));
					resp.setMessage("User Approval Successfull");
					resp.setRequestStatus(true);
					this.usersRepository.save(usr);
					sendMail();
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
//				resp.setMessage("User Edit Successfull");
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
