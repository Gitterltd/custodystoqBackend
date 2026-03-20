package com.muchallen.stoq.utils;

import org.springframework.http.HttpStatus;

import com.muchallen.stoq.elements.RestResponse;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.elements.RestResponseReport;
import com.muchallen.stoq.elements.RestResponseReportsObjects;

public class ErrorUtl {
	 public static RestResponse getFailedMsg() {
		    RestResponse resp = null;
		    RestResponseObject r = new RestResponseObject();
		    r.setRequestStatus(false);
		    r.setMessage("Access denied");
		    resp = new RestResponse(r, HttpStatus.OK);
		    return resp;
		  }
		  
		  public static RestResponseReport getFailedMsg1() {
		    RestResponseReport resp = null;
		    RestResponseReportsObjects r = new RestResponseReportsObjects();
		    r.setRequestStatus(false);
		    r.setMessage("Access denied");
		    resp = new RestResponseReport(r, HttpStatus.OK);
		    return resp;
		  }
}
