package com.muchallen.stoq.api;

import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.services.DashboardService;
import com.muchallen.stoq.services.UsersService;
import com.muchallen.stoq.utils.ErrorUtl;
import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import java.util.Calendar;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/api/v1/dashboard" })
@Api(value = "Dashboard", description = "Dashboard data API")
public class DashboardController {

    @Autowired
    private UsersService userService;

    @Autowired
    private DashboardService dashboardService;

    @RequestMapping(value = { "/data" }, method = { RequestMethod.POST }, consumes = { "application/json",
            "application/xml" }, produces = { "application/json", "application/xml" })
    @ApiOperation(value = "Dashboard data", notes = "Returns company orders (buy/sell) and bond orders (buy/sell) for the given year. If year is omitted or 0, defaults to the current year.")
    public RestResponse getDashboardData(@RequestBody RestRequestObject<Integer> req,
            HttpServletRequest request, HttpServletResponse response) {
        RestResponseObject authorizeStatus = this.userService.authorize(req.getToken(), "dashboardView");
        if (authorizeStatus.isRequestStatus()) {
            Integer year = req.getObject();
            if (year == null || year == 0) {
                year = Calendar.getInstance().get(Calendar.YEAR);
            }
            return new RestResponse(this.dashboardService.getDashboardData(year), HttpStatus.OK);
        }
        return ErrorUtl.getFailedMsg();
    }
}
