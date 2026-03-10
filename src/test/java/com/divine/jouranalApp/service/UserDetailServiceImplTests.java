package com.divine.jouranalApp.service;
import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.repository.UserEntryRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.mockito.Mockito.*;


public class UserDetailServiceImplTests {

    @InjectMocks
    private UserDetailServiceImpl userDetailServiceImpl;

    @Mock
    private UserEntryRepository userEntryRepository;

    @BeforeEach
    public void setup() {

        MockitoAnnotations.initMocks(this);
    }

    @Test
    void loadUserByUsernameTest() {
        UserEntry userEntry = new UserEntry();
        userEntry.setUsername("mradul");
        userEntry.setPassword("fdfdd");
        userEntry.setRoles(List.of("USER"));

        when(userEntryRepository.findByusername(anyString()))
                .thenReturn(userEntry);
        UserDetails user = userDetailServiceImpl.loadUserByUsername("mradul");
        Assertions.assertNotNull(user);
    }
}
