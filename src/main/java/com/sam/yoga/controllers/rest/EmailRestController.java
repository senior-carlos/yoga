package com.sam.yoga.controllers.rest;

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

    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody String to
            , @RequestBody String subject
            , @RequestBody String text) {
        emailService.sendSimpleEmail(to, subject, text);
        return ResponseEntity.ok("Письмо отправлено");
    }
}
