package com.sam.yoga;

import org.junit.jupiter.api.Test;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@Suite
@SelectPackages(value={"com.sam.yoga"})
@SuiteDisplayName("Yoga Application Tests Suite")
class YogaApplicationTests {

    @Test
    void contextLoads() {
    }

}