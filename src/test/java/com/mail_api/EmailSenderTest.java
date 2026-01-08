package com.mail_api;

import java.io.File;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mail_api.email_service.EmailService;

@SpringBootTest
public class EmailSenderTest {

	@Autowired
	private EmailService emailService;

	@Test
	void testEmailSender() {
		System.out.println("Email sender test executed successfully.");

		emailService.sendEmail("mdshoaib3585@gmail.com", "Email From Spring Boot", "Hello How Are you");
	}

	@Test
	void testEmailWithHtml() {

		String html = "" + "<h1> this email is send by Shoaib  </h1>" + "";

		emailService.sendEmailWithtml("mdshoaib3585@gmail.com", "Email From Spring Boot", html);
	}

	@Test
	void testEmailWithFile() {

		emailService.sendEmailWithFile("mdshoaib3585@gmail.com", "Email From Spring Boot",
				"this email contain with file", new File("C:\\Users\\MD SHOAIB\\Pictures\\Screenshots\\Screenshot (113).png"));
	}
}
