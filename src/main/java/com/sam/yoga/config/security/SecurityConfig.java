package com.sam.yoga.config.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Value("${spring.security.user.name}")
    private String adminName;

    @Value("${spring.security.user.password}")
    private String adminPassword;

    // Пути, доступные только админам
    public static final String[] ADMIN_MATCHERS = {
            "/admin/**",
            "/console/*",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/custom-swagger-ui",
            "/swagger-resources/**",
            "/swagger-ui.html",
            "/v3/api-docs.yaml",
            "/v3/api-docs.json",
            "/mail/**"
    };

    // Публичные пути
    public static final String[] PUBLIC_MATCHERS = {
            "/",
            "/buy-course",
            "/auth/**",
            "/error",
            "/public/**",
            "/favicon.ico",
            "/webjars/**",
            "/static/**",
            "/css/**",
            "/js/**",
            "/images/**",
            "/success_pay"
    };

    @Bean
    public InMemoryUserDetailsManager userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails admin = User.builder()
                .username(adminName)
                .password(passwordEncoder.encode(adminPassword))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:8082"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Используем новый обработчик CSRF для совместимости
//        CsrfTokenRequestAttributeHandler requestHandler = new CsrfTokenRequestAttributeHandler();
//        requestHandler.setCsrfRequestAttributeName("_csrf"); // Устанавливаем имя атрибута
        http
                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(HttpMethod.POST, "/").permitAll()
                                .requestMatchers(ADMIN_MATCHERS).hasRole("ADMIN")
                                .requestMatchers(PUBLIC_MATCHERS).permitAll()
                                .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/auth/")
                        .loginProcessingUrl("/auth/login")
                        .defaultSuccessUrl("/admin/cabinet", true)
                        .failureUrl("/auth/?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                        .logoutSuccessUrl("/auth/")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                )
                // ✅ Включаем CSRF-защиту
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/email/send")
                        .csrfTokenRepository(new HttpSessionCsrfTokenRepository())
                        .csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler())
                )

                // ✅ Включаем CORS
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))//Чтобы настроить CORS более гибко, можно создать отдельный CorsConfigurationSource.
                .headers(headers -> headers
                        .contentSecurityPolicy(csp -> csp.policyDirectives(
                                "default-src 'self'; " +
                                        "script-src 'self' 'unsafe-inline' 'unsafe-eval'; " +
                                        "style-src 'self' 'unsafe-inline'; " +
                                        "img-src 'self' data:; " +
                                        "frame-ancestors 'none';")) // Clickjacking защита (запрещаем iframes)
                        .frameOptions(frame -> frame.deny()) // Clickjacking защита
                        .httpStrictTransportSecurity(hsts -> hsts.includeSubDomains(true).maxAgeInSeconds(31536000)) // HSTS на 1 год
                        .referrerPolicy(referrer -> referrer.policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.SAME_ORIGIN))
                );


        //                        Добавить preload и зарегистрировать сайт в списке HSTS
        //
        //                        java
        //                        Копировать
        //                        Редактировать
        //                                .httpStrictTransportSecurity(hsts -> hsts
        //                                        .includeSubDomains(true)
        //                                        .preload(true) // Разрешает загрузку в HSTS Preload List
        //                                        .maxAgeInSeconds(63072000)) // 2 года
        //                        Затем добавить сайт на https://hstspreload.org/.
        //        Это заставит все браузеры автоматически применять HTTPS, даже если пользователь никогда не посещал сайт.


//                .csrf(AbstractHttpConfigurer::disable);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}