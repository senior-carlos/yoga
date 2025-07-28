package com.sam.yoga.controllers.ui;

import com.sam.yoga.model.entity.Admin;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class EnterController {

    @GetMapping("/")
    public String home() {
        return "redirect:/auth/login";
    }

    @GetMapping("/login")
    public String enter(@ModelAttribute("user") Admin admin) {
        return "auth/th_login";

    }
}
