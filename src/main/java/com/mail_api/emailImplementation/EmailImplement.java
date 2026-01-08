package com.mail_api.emailImplementation;

import java.io.File;
import java.io.InputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.mail_api.email_service.EmailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailImplement implements EmailService {

	private JavaMailSender javaMailSender;

	public EmailImplement(JavaMailSender javaMailSender) {

		this.javaMailSender = javaMailSender;
	}

	private Logger logger = LoggerFactory.getLogger(EmailImplement.class);

	@Override
	public void sendEmail(String to, String subject, String message) {
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();

		simpleMailMessage.setTo(to);
		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setText(message);
		simpleMailMessage.setFrom("shoaibsiddiqui7875@gmail.com");
		javaMailSender.send(simpleMailMessage);
		logger.info("Email has been sent ..!");

	}

	@Override
	public void sendEmail(String[] to, String subject, String message) {
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		simpleMailMessage.setTo(to);

		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setText(message);
		simpleMailMessage.setFrom("shoaibsiddiqui7875@gmail.com");
		javaMailSender.send(simpleMailMessage);

	}

	@Override
	public void sendEmailWithtml(String to, String subject, String htmlContent) {
		MimeMessage sMimeMessage = javaMailSender.createMimeMessage();

		try {
			MimeMessageHelper helper = new MimeMessageHelper(sMimeMessage, true, "UTF-8");
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(htmlContent, true);
			helper.setFrom("shoaibsiddiqui7875@gmail.com");
			javaMailSender.send(sMimeMessage);
			logger.info("Email has been sent ..!");
		} catch (MessagingException e) {

			e.printStackTrace();
		}

	}

	@Override
	public void sendEmailWithFile(String to, String subject, String message, File file) {
		MimeMessage createMimeMessage = javaMailSender.createMimeMessage();

		try {
			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(createMimeMessage, true);
			mimeMessageHelper.setTo(to);
			mimeMessageHelper.setFrom("shoaibsiddiqui7875@gmail.com");
			mimeMessageHelper.setText(message);
			mimeMessageHelper.setSubject(subject);
			FileSystemResource fileSystemResource = new FileSystemResource(file);
			mimeMessageHelper.addAttachment(fileSystemResource.getFilename(), file);

			javaMailSender.send(createMimeMessage);
			logger.info("Email has been sent ..!");
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void sendEmailWithFile(String to, String subject, String message, InputStream inputStream) {
		// TODO Auto-generated method stub
		
	}

}
