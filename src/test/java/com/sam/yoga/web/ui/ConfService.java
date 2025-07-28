package com.sam.yoga.web.ui;

import com.sam.yoga.service.YogaUsersService;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class ConfService {
    @Bean
    @Primary // Переопределяет основной бин, если он есть
    public YogaUsersService yogaUsersService() {
        return Mockito.mock(YogaUsersService.class);
    }
}
