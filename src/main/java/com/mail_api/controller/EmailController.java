package com.mail_api.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.mail_api.email_service.EmailService;
import com.mail_api.request.CustomRespones;

import com.mail_api.request.Emailrequest;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<CustomRespones> sendEmail(@RequestBody Emailrequest request) {
        emailService.sendEmailWithtml(request.getTo(), request.getSubject(), request.getMessage());

        return ResponseEntity.ok(CustomRespones.builder()
                .message("Email Sent Successfully !!..")
                .httpStatus(HttpStatus.OK)
                .success(true)
                .build());
    }

    @PostMapping("/send-with-file")
    public ResponseEntity<CustomRespones> sendEmailWithFile(
            @RequestPart Emailrequest request,
            @RequestPart("file") MultipartFile file) throws IOException {

        emailService.sendEmailWithFile(request.getTo(), request.getSubject(), request.getMessage(),
                file.getInputStream());

        return ResponseEntity.ok(CustomRespones.builder()
                .message("Email Sent Successfully !!..")
                .httpStatus(HttpStatus.OK)
                .success(true)
                .build());
    }
}


