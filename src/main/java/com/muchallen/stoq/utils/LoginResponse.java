package com.muchallen.stoq.utils;

import java.math.BigDecimal;
import java.math.BigInteger;

public class LoginResponse {
	 private boolean loginStatus;
	  
	  private String sessID;
	  
	  private String LoginMessage;
	  
	  private String names;
	  
	  private Integer userID;
	  
	  private String batCode;
	  
	  private String[] permissions;
	  
	  private int sharePrice;
	  
	  private int usr_status;
	  
	  private String usr_email;
	  
	  public String[] getPermissions() {
	    return this.permissions;
	  }
	  
	  public void setPermissions(String[] permissions) {
	    this.permissions = permissions;
	  }
	  
	  public String getUsr_email() {
	    return this.usr_email;
	  }
	  
	  public void setUsr_email(String usr_email) {
	    this.usr_email = usr_email;
	  }
	  
	  public int getUsr_status() {
	    return this.usr_status;
	  }
	  
	  public void setUsr_status(int usr_status) {
	    this.usr_status = usr_status;
	  }
	  
	  public Integer getUserID() {
	    return this.userID;
	  }
	  
	  public void setUserID(Integer userID) {
	    this.userID = userID;
	  }
	  
	  public boolean isLoginStatus() {
	    return this.loginStatus;
	  }
	  
	  public void setLoginStatus(boolean loginStatus) {
	    this.loginStatus = loginStatus;
	  }
	  
	  public String getSessID() {
	    return this.sessID;
	  }
	  
	  public void setSessID(String sessID) {
	    this.sessID = sessID;
	  }
	  
	  public String getLoginMessage() {
	    return this.LoginMessage;
	  }
	  
	  public void setLoginMessage(String loginMessage) {
	    this.LoginMessage = loginMessage;
	  }
	  
	  public String getNames() {
	    return this.names;
	  }
	  
	  public void setNames(String names) {
	    this.names = names;
	  }
	  
	  public String getBatCode() {
	    return this.batCode;
	  }
	  
	  public void setBatCode(String brokers) {
	    this.batCode = brokers;
	  }
	  
	  public int getSharePrice() {
	    return this.sharePrice;
	  }
	  
	  public void setSharePrice(int sharePrice) {
	    this.sharePrice = sharePrice;
	  }
}
