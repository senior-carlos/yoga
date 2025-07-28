package com.sam.yoga.model.repository;

import com.sam.yoga.repository.YogaUsersRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class YogaUsersRepositoryTest {

    @Autowired
    private YogaUsersRepository repository;

    @Test
    void repositoryLoads() {
        assertThat(repository).isNotNull();
    }
}
