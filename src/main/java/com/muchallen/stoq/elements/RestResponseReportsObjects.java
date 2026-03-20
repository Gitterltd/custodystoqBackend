package com.muchallen.stoq.elements;

import java.math.BigInteger;

public class RestResponseReportsObjects {
	public String message;
	  
	  private Object payload;
	  
	  private boolean requestStatus;
	  
	  private BigInteger totalAmountShares;
	  
	  private BigInteger totalAmountPayments;
	  
	  private BigInteger totalAmountBatch;
	  
	  private String brkName;
	  
	  private String custName;
	  
	  public BigInteger getTotalAmountShares() {
	    return this.totalAmountShares;
	  }
	  
	  public void setTotalAmountShares(BigInteger totalAmountShares) {
	    this.totalAmountShares = totalAmountShares;
	  }
	  
	  public BigInteger getTotalAmountPayments() {
	    return this.totalAmountPayments;
	  }
	  
	  public void setTotalAmountPayments(BigInteger totalAmountPayments) {
	    this.totalAmountPayments = totalAmountPayments;
	  }
	  
	  public BigInteger getTotalAmountBatch() {
	    return this.totalAmountBatch;
	  }
	  
	  public void setTotalAmountBatch(BigInteger totalAmountBatch) {
	    this.totalAmountBatch = totalAmountBatch;
	  }
	  
	  public String getBrkName() {
	    return this.brkName;
	  }
	  
	  public void setBrkName(String brkName) {
	    this.brkName = brkName;
	  }
	  
	  public String getCustName() {
	    return this.custName;
	  }
	  
	  public void setCustName(String custName) {
	    this.custName = custName;
	  }
	  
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
