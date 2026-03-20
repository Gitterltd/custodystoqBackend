package com.muchallen.stoq.elements;

public class ResetPasswordObject {
	 private String usrEmail;
	  
	  private String usr_password;
	  
	  private String message;
	  
	  private boolean status;
	  
	  public boolean isStatus() {
	    return this.status;
	  }
	  
	  public void setStatus(boolean status) {
	    this.status = status;
	  }
	  
	  public String getMessage() {
	    return this.message;
	  }
	  
	  public void setMessage(String message) {
	    this.message = message;
	  }
	  
	  public String getUsrEmail() {
	    return this.usrEmail;
	  }
	  
	  public void setUsrEmail(String usrEmail) {
	    this.usrEmail = usrEmail;
	  }
	  
	  public String getUsr_password() {
	    return this.usr_password;
	  }
	  
	  public void setUsr_password(String usr_password) {
	    this.usr_password = usr_password;
	  }
}
