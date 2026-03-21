package com.muchallen.stoq.api;

import com.muchallen.stoq.elements.OrderReportRequest;
import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Companies;
import com.muchallen.stoq.services.CompaniesService;
import com.muchallen.stoq.services.CustomerOrderService;
import com.muchallen.stoq.services.UsersService;
import com.muchallen.stoq.utils.ErrorUtl;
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
@RequestMapping({ "/api/v1/reports" })
@Api(value = "Reports", description = "Customer Orders Reports API")
public class ReportsController {

    @Autowired
    private UsersService userService;

    @Autowired
    private CompaniesService companiesService;

    @Autowired
    private CustomerOrderService customerOrderService;

    @RequestMapping(value = { "/companies-dropdown" }, method = { RequestMethod.POST }, consumes = { "application/json",
            "application/xml" }, produces = { "application/json", "application/xml" })
    @ApiOperation(value = "Companies dropdown", notes = "Returns the full list of companies for populating a dropdown.")
    public RestResponse companiesDropdown(@RequestBody RestRequestObject<Companies> req,
            HttpServletRequest request, Pageable pageable, HttpServletResponse response) {
        RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "reportOrdersByCompany");
        RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
        if (authorizeStatus.isRequestStatus()) {
            resp = new RestResponse(this.companiesService.list(null, pageable), HttpStatus.OK);
        } else {
            resp = ErrorUtl.getFailedMsg();
        }
        return resp;
    }

    @RequestMapping(value = { "/orders-by-date" }, method = { RequestMethod.POST }, consumes = { "application/json",
            "application/xml" }, produces = { "application/json", "application/xml" })
    @ApiOperation(value = "Orders by date range", notes = "Returns all customer orders created within the given startDate and endDate range. Paginated.")
    public RestResponse ordersByDateRange(@RequestBody RestRequestObject<OrderReportRequest> req,
            HttpServletRequest request, Pageable pageable, HttpServletResponse response) {
        RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "reportOrdersByDate");
        RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
        if (authorizeStatus.isRequestStatus()) {
            OrderReportRequest filter = (OrderReportRequest) req.getObject();
            resp = new RestResponse(
                    this.customerOrderService.reportByDateRange(filter.getStartDate(), filter.getEndDate(), pageable),
                    HttpStatus.OK);
        } else {
            resp = ErrorUtl.getFailedMsg();
        }
        return resp;
    }

    @RequestMapping(value = { "/orders-by-company" }, method = { RequestMethod.POST }, consumes = { "application/json",
            "application/xml" }, produces = { "application/json", "application/xml" })
    @ApiOperation(value = "Orders by company", notes = "Returns all customer orders belonging to the given company ID. Paginated.")
    public RestResponse ordersByCompany(@RequestBody RestRequestObject<OrderReportRequest> req,
            HttpServletRequest request, Pageable pageable, HttpServletResponse response) {
        RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "reportOrdersByCompany");
        RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
        if (authorizeStatus.isRequestStatus()) {
            OrderReportRequest filter = (OrderReportRequest) req.getObject();
            resp = new RestResponse(
                    this.customerOrderService.reportByCompany(filter.getCompName(), pageable),
                    HttpStatus.OK);
        } else {
            resp = ErrorUtl.getFailedMsg();
        }
        return resp;
    }

    @RequestMapping(value = { "/orders-by-bondtype" }, method = { RequestMethod.POST }, consumes = { "application/json",
            "application/xml" }, produces = { "application/json", "application/xml" })
    @ApiOperation(value = "Orders by bond type", notes = "Returns all customer orders for the given bond type ID (btId). Paginated.")
    public RestResponse ordersByBondType(@RequestBody RestRequestObject<OrderReportRequest> req,
            HttpServletRequest request, Pageable pageable, HttpServletResponse response) {
        RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "reportOrdersByBondType");
        RestResponse resp = new RestResponse(authorizeStatus, HttpStatus.ACCEPTED);
        if (authorizeStatus.isRequestStatus()) {
            OrderReportRequest filter = (OrderReportRequest) req.getObject();
            resp = new RestResponse(
                    this.customerOrderService.reportByBondType(filter.getBtDescription(), pageable),
                    HttpStatus.OK);
        } else {
            resp = ErrorUtl.getFailedMsg();
        }
        return resp;
    }
}
