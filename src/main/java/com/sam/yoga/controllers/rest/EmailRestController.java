package com.sam.yoga.controllers.rest;

import com.sam.yoga.model.dto.EmailRequest;
import com.sam.yoga.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailRestController {
    //TODO to controller set cheking crsf-token

    private final EmailService emailService;


    @PostMapping("/send")
    public ResponseEntity<String> sendEmails(@RequestBody EmailRequest emailRequest) {
        emailService.sendEmailsWithResults(emailRequest.getTo(), emailRequest.getSubject(), emailRequest.getText());
//        Exception
        return ResponseEntity.ok("Письмо отправлено");

    }



}
