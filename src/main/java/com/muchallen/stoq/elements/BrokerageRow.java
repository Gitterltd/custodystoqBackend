package com.muchallen.stoq.elements;

public class BrokerageRow {
	 private String brokerName;
	  
	  private String batchSize;
	  
	  private String totalAmount;
	  
	  private int totalShares;
	  
	  private String totalApplications;
	  
	  public String getBrokerName() {
	    return this.brokerName;
	  }
	  
	  public String getTotalApplications() {
	    return this.totalApplications;
	  }
	  
	  public void setTotalApplications(String totalApplications) {
	    this.totalApplications = totalApplications;
	  }
	  
	  public void setBrokerName(String brokerName) {
	    this.brokerName = brokerName;
	  }
	  
	  public String getBatchSize() {
	    return this.batchSize;
	  }
	  
	  public void setBatchSize(String batchSize) {
	    this.batchSize = batchSize;
	  }
	  
	  public String getTotalAmount() {
	    return this.totalAmount;
	  }
	  
	  public void setTotalAmount(String totalAmount) {
	    this.totalAmount = totalAmount;
	  }
	  
	  public int getTotalShares() {
	    return this.totalShares;
	  }
	  
	  public void setTotalShares(int totalShares) {
	    this.totalShares = totalShares;
	  }
}
