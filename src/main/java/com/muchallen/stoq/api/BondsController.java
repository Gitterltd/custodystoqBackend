package com.muchallen.stoq.api;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Pageable;

import com.muchallen.stoq.entities.Bonds;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.services.BondsService;
import com.muchallen.stoq.services.UsersService;
import com.muchallen.stoq.utils.ErrorUtl;
import org.springframework.http.HttpStatus;
import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;

import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;

@RestController
@RequestMapping({ "/api/v1/bonds" })
@Api(value = "Bonds management", description = "Bonds management API")
public class BondsController {

	@Autowired
	BondsService bondsService;

	@Autowired
	UsersService userService;

	@RequestMapping(value = { "/listall" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Bonds list", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse listall(@RequestBody RestRequestObject<Bonds> req, HttpServletRequest request,
			Pageable pageable, HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listBonds");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.listall((Bonds) req.getObject(), pageable), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/list" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "list Bonds", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse list(@RequestBody RestRequestObject<Bonds> req, HttpServletRequest request, Pageable pageable,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listBonds");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.list((Bonds) req.getObject(), pageable), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/search" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Search  Bond", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse search(@RequestBody RestRequestObject<Bonds> req, HttpServletRequest request, Pageable pageable,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "search_Bonds");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.search((Bonds) req.getObject(), pageable), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/create" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Creates bond if doesnt exists", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse create(@RequestBody RestRequestObject<Bonds> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "createbranch");
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.create((Bonds) req.getObject()), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/edit" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Edit  Bonds", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse edit(@RequestBody RestRequestObject<Bonds> req, HttpServletRequest request,
			HttpServletResponse response) {
		System.out.println("Request for Customer amendment =================================> ");
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "editCustomer");

		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.edit((Bonds) req.getObject()), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/approve" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Approve Bonds", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse approve(@RequestBody RestRequestObject<Bonds[]> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "ApproveUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.approve(req), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/reject" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Reject Bonds", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse reject(@RequestBody RestRequestObject<Bonds[]> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "ApproveUsers");
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.bondsService.reject(req), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

}
