package com.muchallen.stoq.utils;

import org.apache.log4j.Logger;

public class Lg {
	static Logger log = Logger.getLogger(com.muchallen.stoq.utils.Lg.class.getName());
	  
	  public static void storeLog(String msg) {
	    log.info(msg);
	  }
	  
	  public void storeErrorLog(Exception msg) {
	    log.debug("Error", msg);
	  }
}
