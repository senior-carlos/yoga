package com.sam.yoga.web.ui;

import com.sam.yoga.config.security.SecurityConfig;
import com.sam.yoga.repository.YogaUsersRepository;
import com.sam.yoga.service.YogaUsersService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TestCorsController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc
class CorsTests {
    @Autowired
    private MockMvc mockMvc;
    @Mock
    private YogaUsersService yogaUsersService;
    @Mock
    private YogaUsersRepository yogaUsersRepository;


    @Test
    void testCorsHeaders() throws Exception {
        mockMvc.perform(options("/test-cors")
                        .header("Origin", "http://localhost:8082")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:8082"))
                .andExpect(header().string("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS"));
    }


    @Test
    void testCorsHeadersf() throws Exception {
        mockMvc.perform(options("/buy-course")
                        .header("Origin", "http://localhost:8082")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:8082"))
                .andExpect(header().string("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS"));
    }
//    @Test
//    void testCorsHeaders() throws Exception {
//        mockMvc.perform(get(api).with(httpBasic(username, password)))
//                .andExpect(status().isOk())
//                .andExpect((ResultMatcher) content().string("Hello, CORS!"));
//    }
}

