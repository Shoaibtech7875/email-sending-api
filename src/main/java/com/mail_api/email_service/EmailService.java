package com.mail_api.email_service;

import java.io.File;
import java.io.InputStream;


public interface EmailService {

	// single person
	void sendEmail(String to, String subject, String message);

	// multiple person
	void sendEmail(String to[], String subject, String message);

	// With HTML
	void sendEmailWithtml(String to, String subject, String htmlContent);

	// With File
	void sendEmailWithFile(String to, String subject, String message, File file);

	void sendEmailWithFile(String to, String subject, String message, InputStream inputStream);
	
	
	

}
