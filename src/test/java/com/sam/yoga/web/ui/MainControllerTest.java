package com.sam.yoga.web.ui;

import com.sam.yoga.controllers.ui.EnterController;
import com.sam.yoga.controllers.ui.ErrorController;
import com.sam.yoga.controllers.ui.MainController;
import com.sam.yoga.service.YogaUsersService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {MainController.class, ErrorController.class, EnterController.class,TestAuthController.class})
@AutoConfigureMockMvc(addFilters = false) // Отключаем security фильтры для упрощения тестов
class MainControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private YogaUsersService userService;

    @Value("${spring.security.user.name}")
    private String adminName;

    @Value("${spring.security.user.password}")
    private String adminPassword;

    @TestConfiguration
    static class MockConfig {
        @Bean
        public YogaUsersService mockYogaUsersService() {
            return mock(YogaUsersService.class); // Создаем мок вручную
        }
    }


    @Test
    void whenValidAdminToLoginWithCSRF_thenSuccess() throws Exception {
        mockMvc.perform(post("/test-auth/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("username", adminName)
                        .param("password", adminPassword)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Успешный вход"));
    }

    @Test
    void whenValidAdminToLoginWithoutCSRF_thenSuccess() throws Exception {
        mockMvc.perform(post("/test-auth/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("username", adminName)
                        .param("password", adminPassword)
                        .with(csrf().useInvalidToken()))
                .andExpect(status().isForbidden())
                .andExpect(content().string("Отсутствует или неправильный CSRF"));
    }

    @Test
    void whenValidFormSubmission_thenRedirectToSuccessPage() throws Exception {
        // Настраиваем mock сервиса
        when(userService.findUserByEmail(any())).thenReturn(Optional.empty());

        mockMvc.perform(post("/buy-course")
                        .contentType(MediaType.TEXT_HTML_VALUE)
                        .param("name", "Test User")
                        .param("email", "test@example.com")
                        .param("course", "YOGA_PLUS_FORTY") // Используйте реальное значение из enum Courses
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/success_pay"));
    }

    @Test
    void whenInvalidCsrfToken_thenReturnsForbidden() throws Exception {
        mockMvc.perform(post("/buy-course")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .with(csrf().useInvalidToken()) // Неправильный CSRF токен
                        .param("name", "Test User")
                        .param("email", "test@example.com")
                        .param("course", "YOGA_PLUS_FORTY"))
                .andDo(print())
                .andExpect(status().isForbidden());
    }
}