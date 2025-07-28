package com.sam.yoga.web.ui;

import com.sam.yoga.config.security.SecurityConfig;
import com.sam.yoga.controllers.ui.EnterController;
import com.sam.yoga.controllers.ui.ErrorController;
import com.sam.yoga.controllers.ui.MainController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {ErrorController.class, EnterController.class
        , MainController.class, TestCorsController.class, TestAuthController.class
        , MainControllerTest.class, EnterController.class})
@Import({SecurityConfig.class, ConfService.class})
@WithMockUser
class HeaderSecurityTests {

    @Autowired
    private MockMvc mockMvc;

    @Value("${spring.security.user.name}")
    private String adminName;

    @Value("${spring.security.user.password}")
    private String adminPassword;


    @Test
    void testHstsHeaderClient() throws Exception {//Проверяет, что сервер возвращает заголовок HSTS (HTTP Strict Transport Security).
        mockMvc.perform(post("/buy-course")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", "Test User")
                        .param("email", "test@example.com")
                        .param("course", "YOGA_PLUS_FORTY")
                        .secure(true))
                .andExpect(header().exists("Strict-Transport-Security"))
                .andExpect(header().string("Strict-Transport-Security",
                        matchesPattern("max-age=31536000\\s*;\\s*includeSubDomains")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/success_pay"));
    }

    @Test
    void testHstsHeaderAdmin() throws Exception {//Проверяет, что сервер возвращает заголовок HSTS (HTTP Strict Transport Security).
        mockMvc.perform(post("/test-auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("username", adminName)
                        .param("password", adminPassword)
//                        .cookie(new Cookie("XSRF-TOKEN", csrfToken)) // 3. Добавляем cookie если нужно
                        .secure(true))
                .andExpect(header().exists("Strict-Transport-Security"))
                .andExpect(header().string("Strict-Transport-Security",
                        matchesPattern("max-age=31536000\\s*;\\s*includeSubDomains")))
                .andExpect(status().isOk())
                .andExpect(content().string("Успешный вход"));
    }


    @Test
    @WithMockUser(roles = "ADMIN,USER")
//Защищает от атак Clickjacking (когда злоумышленник встраивает вашу страницу в невидимый фрейм и перехватывает клики пользователя)
    void testClickjackingProtection() throws Exception {
        mockMvc.perform(get("/test-cors"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Frame-Options", "DENY"));
    }

    @Test
    void testContentSecurityPolicy() throws Exception {//Защищает от XSS (межсайтового скриптинга), подгрузки вредоносных скриптов/стилей.
        mockMvc.perform(get("/test-cors"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Security-Policy",
                        "default-src 'self'; script-src 'self' 'unsafe-inline' 'unsafe-eval'; " +
                                "style-src 'self' 'unsafe-inline'; img-src 'self' data:; frame-ancestors 'none';"));
    }
}