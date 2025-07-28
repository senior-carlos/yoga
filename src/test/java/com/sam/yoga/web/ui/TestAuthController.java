package com.sam.yoga.web.ui;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test-auth")
public class TestAuthController {
    @Value("${spring.security.user.name}")
    private String adminName;

    @Value("${spring.security.user.password}")
    private String adminPassword;

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam(name = "username") String username,
            @RequestParam(name = "password") String password,
            HttpServletRequest request,
            HttpServletResponse response) {
        CsrfToken csrfToken = (CsrfToken) request.getAttribute("_csrf");
        if (csrfToken == null || !csrfToken.getToken().equals(request.getParameter(csrfToken.getParameterName()))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Отсутствует или неправильный CSRF");
        }
        else if (adminName.equals(username) && adminPassword.equals(password)) {
            return ResponseEntity.ok("Успешный вход");
        }
        else
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Недействительные учетные данные");
    }
}