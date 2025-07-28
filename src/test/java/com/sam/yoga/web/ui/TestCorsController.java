package com.sam.yoga.web.ui;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test-cors")
public class TestCorsController {

    @GetMapping
    public String testGet() {
        return "GET успешно";
    }

    @PostMapping
    public String testPost() {
        return "POST успешно";
    }
}