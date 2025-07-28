package com.sam.yoga.model.db;

import com.sam.yoga.DataBaseIntegrationTest;
import com.sam.yoga.config.security.EncryptorConvertor;
import com.sam.yoga.model.entity.User;
import com.sam.yoga.repository.YogaUsersRepository;
import com.sam.yoga.service.CryptoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({CryptoService.class, EncryptorConvertor.class})
@TestPropertySource(properties = {
        "ENCRYPTION_PASSWORD=testPassword123",
        "ENCRYPTION_SALT=12345678"
})
public class YogaUsersRepositoryTest extends DataBaseIntegrationTest {

    @Autowired
    private YogaUsersRepository repository;



    @BeforeEach
    void setup() {
        User user1 = new User();
        user1.setName("Test User 1");
        user1.setEmail("testuser1@example.com");
        repository.save(user1);
    }


    @Test
    void testUserRepository() {
        assertEquals(2, repository.count());
    }
}
