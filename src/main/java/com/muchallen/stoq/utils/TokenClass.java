package com.muchallen.stoq.utils;

public class TokenClass {
	 private String token;
	  
	  private String usrAuthSalt;
	  
	  public String getToken() {
	    return this.token;
	  }
	  
	  public void setToken(String token) {
	    this.token = token;
	  }
	  
	  public String getAuthSalt() {
	    return this.usrAuthSalt;
	  }
	  
	  public void setAuthSalt(String authSalt) {
	    this.usrAuthSalt = authSalt;
	  }
}
