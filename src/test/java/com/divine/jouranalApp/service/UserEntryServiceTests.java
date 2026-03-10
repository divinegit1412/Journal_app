package com.divine.jouranalApp.service;

import com.divine.jouranalApp.repository.UserEntryRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.PathVariable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
@Disabled
@SpringBootTest
public class UserEntryServiceTests {

    @Autowired
    private UserEntryRepository userEntryRepository;

    @Disabled
    @Test
    public void tests (){

        assertNotNull(userEntryRepository.findByUsername("jay"));
    }
    @ParameterizedTest
    @CsvSource({
            "4,2,2",
            "8,4,4",
            "9,3,3"
    })
    public void test (int expected , int a, int b ){
        assertEquals( expected , a + b);
        assertNotNull(userEntryRepository.findByUsername("jay"));
    }
}
