package com.muchallen.stoq.elements;

public class RestResponseObject {
	public String message;
	  
	  private Object payload;
	  
	  private boolean requestStatus;
	  
	  public String getMessage() {
	    return this.message;
	  }
	  
	  public void setMessage(String message) {
	    this.message = message;
	  }
	  
	  public Object getPayload() {
	    return this.payload;
	  }
	  
	  public void setPayload(Object payload) {
	    this.payload = payload;
	  }
	  
	  public boolean isRequestStatus() {
	    return this.requestStatus;
	  }
	  
	  public void setRequestStatus(boolean requestStatus) {
	    this.requestStatus = requestStatus;
	  }
}
