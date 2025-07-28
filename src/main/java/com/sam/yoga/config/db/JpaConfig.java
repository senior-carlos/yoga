package com.sam.yoga.config.db;

import com.sam.yoga.config.security.EncryptorConvertor;
import com.sam.yoga.service.CryptoService;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

import java.util.Map;

@Configuration
public class JpaConfig {

    @Bean
    @DependsOn("cryptoService") // Важно: указываем зависимость
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(
            CryptoService cryptoService) {
        return props -> props.put(
                "hibernate.type_converters",
                Map.of("cryptoConverter", new EncryptorConvertor(cryptoService))
        );
    }
}