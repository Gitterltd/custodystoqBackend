package com.muchallen.stoq.elements;

public class RestRequestObject<T> {
	  private String token;
	  
	  private T object;
	  
	  public String getToken() {
	    return this.token;
	  }
	  
	  public void setToken(String token) {
	    this.token = token;
	  }
	  
	  public T getObject() {
	    return this.object;
	  }
	  
	  public void setObject(T object) {
	    this.object = object;
	  }
}
