package com.muchallen.stoq.api;

/*import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonGenerationException;
import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonProcessingException;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.JsonMappingException;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.SerializationFeature;*/
import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Companies;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.services.CompaniesService;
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
@RequestMapping({ "/api/v1/companies" })
@Api(value = "Companies management", description = "Companies management API")
public class CompaniesController {

	@Autowired
	CompaniesService companiesService;

	@Autowired
	UsersService userService;

	@RequestMapping(value = { "/listall" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "Companies list", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse listall(@RequestBody RestRequestObject<Companies> req, HttpServletRequest request,
			Pageable pageable, HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listCompanies");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.companiesService.listall((Companies) req.getObject(), pageable),
					HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

	@RequestMapping(value = { "/list" }, method = { RequestMethod.POST }, consumes = { "application/json",
			"application/xml" }, produces = { "application/json", "application/xml" })
	@ApiOperation(value = "List Companies", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
	public RestResponse list(@RequestBody RestRequestObject<Companies> req, HttpServletRequest request,
			Pageable pageable, HttpServletResponse response) {
		RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "listCompanies");
		RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
		if (authorizeStatus.isRequestStatus()) {
			resp = new RestResponse(this.companiesService.list((Companies) req.getObject(), pageable),
					HttpStatus.OK);
		} else {
			resp = ErrorUtl.getFailedMsg();
		}
		return resp;
	}

}
