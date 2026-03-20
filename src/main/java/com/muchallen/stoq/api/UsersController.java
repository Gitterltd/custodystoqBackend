package com.muchallen.stoq.api;

import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;
import com.muchallen.stoq.elements.ResetPasswordObject;
import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.services.UsersService;
import com.muchallen.stoq.utils.ErrorUtl;
import com.muchallen.stoq.utils.LoginResponse;
import com.muchallen.stoq.utils.UserLogin;
import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/api/v1/users" })
@Api(value = "User management", description = "User management API")
public class UsersController {
	@Autowired
	private UsersService userService;

	@RequestMapping(value = { "/login" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "User login", notes = "User login")
	public LoginResponse login(@RequestBody UserLogin loginRequest, HttpServletRequest request,
			HttpServletResponse response) {
		
		return this.userService.userLogin(loginRequest);
	}

	@RequestMapping(value = { "/logout" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "User logout", notes = "User logout")
	public LoginResponse userLogOut(@RequestBody RestRequestObject req, HttpServletRequest request,
			HttpServletResponse response) {
		return this.userService.logout(req);
	}

	@RequestMapping(value = { "/create" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Creates a user if doesnt exists", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse create(@RequestBody RestRequestObject<Users> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "createUser");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.userService.create((Users) req.getObject()), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/reset" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "User login", notes = "User login")
	public ResetPasswordObject reset(@RequestBody ResetPasswordObject resetPassword, HttpServletRequest request,
			HttpServletResponse response) {
		return this.userService.reset(resetPassword);
	}

	@RequestMapping(value = { "/listall" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Listing all users", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse list(@RequestBody RestRequestObject<Users> req, HttpServletRequest request, Pageable pageable,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listUsers");
		Users user = this.userService.getEmail(req.getToken(), "listUsers");

		//Branch branch = user.getUsrBrCode();

		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>   Have reached here -------------");

		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		System.out.println(authorizeStatus.message);
		if (authorizeStatus.isRequestStatus()) {

			 
				resp = new RestResponse(this.userService.listUsers((Users) req.getObject(), pageable), HttpStatus.OK);

		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/approve" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Approve user", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse approve(@RequestBody RestRequestObject<Users[]> req, HttpServletRequest request,
			HttpServletResponse response) {

		System.out.println(" >>>>>>>>>>>>>>      Approve User RECEIVED REQUEST");
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "ApproveUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.userService.approve(req), HttpStatus.OK);
			System.out.println(" >>>>>>>>>>>>>>      Approve User Success");
		} else {
			resp = ErrorUtl.getFailedMsg();
			System.out.println(" >>>>>>>>>>>>>>      Approve User Failed");
		}
		return resp;
	}

	@RequestMapping(value = { "/reject" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Reject user", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse reject(@RequestBody RestRequestObject<Users[]> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "RejectUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.userService.reject(req), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/edit" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Edit user", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse edit(@RequestBody RestRequestObject<Users> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "EditUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.userService.edit((Users) req.getObject()), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/search" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Search users", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse search(@RequestBody RestRequestObject<Users> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "SearchUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.userService.search((Users) req.getObject()), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}
}
