package com.muchallen.stoq.utils;


import java.util.Properties;
import javax.mail.Address;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Mailer {
	 final String from = "IPO_Portal_Admin@noreply.com";
	  
	  final String host = "172.16.4.64";
	  
	  final String port = "25";
	  
	  final String socketFactoryClass = "javax.net.ssl.ExchangeSSLSocketFactory";
	  
	  String to;
	  
	  String subject;
	  
	  String content;
	  
	  public Mailer(){}
	  
	  public Mailer(String to, String subject, String content) {
	    this.to = to;
	    this.subject = subject;
	    this.content = content;
	  }
	  
	  public void send() {
	    try {
	      Properties properties = System.getProperties();
	      properties.setProperty("mail.smtp.host", "172.16.4.64");
	      properties.setProperty("mail.smtp.socketFactory.port", "25");
	      properties.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.ExchangeSSLSocketFactory");
	      properties.setProperty("mail.smtp.port", "25");
	      properties.setProperty("mail.smtp.starttls.enable", "false");
	      Session session = Session.getDefaultInstance(properties);
	      MimeMessage mimeMessage = new MimeMessage(session);
	      mimeMessage.setFrom((Address)new InternetAddress("IPO_Portal_Admin@noreply.com"));
	      mimeMessage.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(this.to));
	      mimeMessage.setSubject(this.subject);
	      mimeMessage.setContent(this.content, "text/html");
	      Transport.send((Message)mimeMessage);
	    } catch (Exception e) {
	      e.printStackTrace();
	    } 
	  }
}
