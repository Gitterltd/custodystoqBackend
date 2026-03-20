package com.muchallen.stoq.services;

import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.UserRoles;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.repositories.UserRoleRepository;
import com.muchallen.stoq.repositories.UsersRepository;

import java.util.Calendar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserRoleService {
	@Autowired
	private UserRoleRepository userRoleRepository;
	
	@Autowired
	private UsersRepository usersRepository;
	

	public RestResponseObject create(RestRequestObject<UserRoles[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating User Roles");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (UserRoles r : (UserRoles[]) req.getObject()) {
			try {
				UserRoles app = new UserRoles();
				int val = r.getUsroleInputter().getUsrCode();
				app.setUsroleCdate(Calendar.getInstance().getTime());
				app.setUsroleDate(Calendar.getInstance().getTime());
				app.setUsroleMdate(Calendar.getInstance().getTime());
				app.setUsroleInputter(user);
				app.setUsroleStatus("2");
				app.setUsroleRoleCode(r.getUsroleRoleCode());
				app.setUsroleUsrCode(r.getUsroleUsrCode());
				app.setUsroleRoleCode(r.getUsroleRoleCode());
				UserRoles createdParam = (UserRoles) this.userRoleRepository.save(app);
				resp.setMessage("Success");
				resp.setPayload(createdParam);
				resp.setRequestStatus(true);
			} catch (Exception er) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(er.toString());
				resp.setRequestStatus(true);
			}
		}
		return resp;
	}

	public RestResponseObject revoke(RestRequestObject<UserRoles[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error Revoking User Roles");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (UserRoles r : (UserRoles[]) req.getObject()) {
			try {
				UserRoles app = this.userRoleRepository.findForDeletion(r.getUsroleUsrCode(), r.getUsroleRoleCode());
				this.userRoleRepository.delete(app);
				resp.setMessage("Role Removal Success");
				resp.setRequestStatus(true);
			} catch (Exception er) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(er.toString());
				resp.setRequestStatus(true);
			}
		}
		return resp;
	}

	public RestResponseObject edit(UserRoles req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error Editting Batch");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		UserRoles app = this.userRoleRepository.findByUsroleCode(req.getUsroleCode());
		if (app == null) {
			resp.setMessage("System Param not found");
			resp.setRequestStatus(true);
		} else {
			try {
				if (app.getUsroleStatus().equalsIgnoreCase("2")) {
					app.setUsroleDate(Calendar.getInstance().getTime());
					app.setUsroleAuthoriser(user);
					app.setUsroleStatus("2");
					app.setUsroleRoleCode(req.getUsroleRoleCode());
					app.setUsroleCode(req.getUsroleCode());
					UserRoles createdParam = (UserRoles) this.userRoleRepository.save(app);
					resp.setPayload(createdParam);
					resp.setRequestStatus(true);
					resp.setMessage("UserRole Edit Successfull");
				} else {
					resp.setMessage("UserRole is Inactive");
					resp.setRequestStatus(true);
				}
			} catch (Exception e) {
				resp.setMessage("Server Error. Please try again later.");
				System.err.println(e.toString());
				resp.setRequestStatus(true);
			}
		}
		return resp;
	}

	public RestResponseObject listRoles(UserRoles usr, Pageable page) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setRequestStatus(false);
		System.out.println("User role being sent " + usr.getUsroleUsrCode().toString());
		Page<UserRoles> cust = this.userRoleRepository.findSpecific(usr.getUsroleUsrCode(), page);
		if (cust == null) {
			resp.setRequestStatus(true);
			resp.setPayload(cust);
			resp.setMessage("Roles not found");
		} else {
			resp.setRequestStatus(true);
			resp.setPayload(cust);
			resp.setMessage("Success");
		}
		return resp;
	}

	public RestResponseObject approve(RestRequestObject<UserRoles[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error Approving User Roles");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			for (UserRoles r : (UserRoles[]) req.getObject()) {
				try {
					UserRoles app = this.userRoleRepository.findForDeletion(r.getUsroleUsrCode(),
							r.getUsroleRoleCode());
					if (app.getUsroleStatus().equalsIgnoreCase("2")) {
						app.setUsroleStatus("1");
						app.setUsroleAuthoriser(user);
						app.setUsroleDate(Calendar.getInstance().getTime());
						app.setUsroleMdate(Calendar.getInstance().getTime());
						UserRoles updatedRole = (UserRoles) this.userRoleRepository.save(app);
						resp.setPayload(updatedRole);
						resp.setMessage("Role Approval Success");
						resp.setRequestStatus(true);
					} else {
						resp.setMessage("Role is not set for Approval");
						resp.setRequestStatus(true);
					}
				} catch (Exception er) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(er.toString());
					resp.setRequestStatus(true);
				}
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject reject(RestRequestObject<UserRoles[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error Rejecting User Roles");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			for (UserRoles r : (UserRoles[]) req.getObject()) {
				try {
					UserRoles app = this.userRoleRepository.findForDeletion(r.getUsroleUsrCode(),
							r.getUsroleRoleCode());
					if (app.getUsroleStatus().equalsIgnoreCase("2")) {
						System.out.println("User Authorizer" + r.getUsroleAuthoriser());
						app.setUsroleStatus("3");
						app.setUsroleAuthoriser(user);
						app.setUsroleDate(Calendar.getInstance().getTime());
						app.setUsroleMdate(Calendar.getInstance().getTime());
						UserRoles updatedRole = (UserRoles) this.userRoleRepository.save(app);
						resp.setPayload(updatedRole);
						resp.setMessage("Role Rejection Success");
						resp.setRequestStatus(true);
					} else {
						resp.setMessage("Role is not set for Approval");
						resp.setRequestStatus(true);
					}
				} catch (Exception er) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(er.toString());
					resp.setRequestStatus(true);
				}
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
}
