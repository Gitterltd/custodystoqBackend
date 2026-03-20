package com.muchallen.stoq.api;

import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonGenerationException;
import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonProcessingException;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.JsonMappingException;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.SerializationFeature;
import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Customers;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.services.CustomerService;
import com.muchallen.stoq.services.UsersService;
import com.muchallen.stoq.utils.ErrorUtl;
import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping({ "/api/v1/customer" })
@Api(value = "Customer management", description = "Customer management API")
public class CustomerController {
	
	@Autowired
	CustomerService customerService;

	@Autowired
	UsersService userService;

	@RequestMapping(value = { "/listallCust" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Customer list", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse list(@RequestBody RestRequestObject<Customers> req, HttpServletRequest request, Pageable pageable,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listCustomer");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.listall((Customers) req.getObject(), pageable), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/listCustomer" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Customer list", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse listCustomer(@RequestBody RestRequestObject<Customers> req, HttpServletRequest request,
			Pageable pageable, HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listCustomer");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.list((Customers) req.getObject()), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/listall" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Customer list Approved", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse listCustomerAllowed(@RequestBody RestRequestObject<Customers> req, HttpServletRequest request,
			Pageable pageable, HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listCustomers");
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			
//			if (user.getUsrSuper() == 1) {
				
				resp = new RestResponse(this.customerService.listall((Customers) req.getObject(), pageable), HttpStatus.OK);


//			}else {
//				
//				resp = new RestResponse(this.customerService.list((Customers) req.getObject(), pageable), HttpStatus.OK);
//			}
			
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
//		ObjectMapper mapper = new ObjectMapper();
//        try {
//            String json = mapper.writeValueAsString(resp);
//            System.out.println("===================================");
//            System.out.println(json);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
		
		return resp;
	}

	@RequestMapping(value = { "/create" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Creates a Customer if doesnt exists", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse create(@RequestBody RestRequestObject<Customers> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "createbranch");
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.create((Customers) req.getObject(),user), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/edit" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Edit  Customer", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse edit(@RequestBody RestRequestObject<Customers> req, HttpServletRequest request,
			HttpServletResponse response) {
		System.out.println("Request for Customer amendment =================================> ");
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "editCustomer");
		
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.edit((Customers) req.getObject(),user), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/search" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Search  Customer", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse search(@RequestBody RestRequestObject<Customers> req, HttpServletRequest request,
			Pageable pageable, HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "search_Customer");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.search((Customers) req.getObject(), pageable), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/approve" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Approve Customer", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse approve(@RequestBody RestRequestObject<Customers[]> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "ApproveUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.approve(req,user), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/reject" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Reject Customer", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse reject(@RequestBody RestRequestObject<Customers[]> req, HttpServletRequest request,
			HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "ApproveUsers");
		Users user = this.userService.getEmail(req.getToken(), "listUsers");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.customerService.reject(req,user), HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

}
