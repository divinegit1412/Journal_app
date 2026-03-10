package com.divine.jouranalApp.service;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @Test
    void mailTest(){
        emailService.sendEmail("mradul.divine@gmail.com" ,
                " testing java mail sender" ,
                "hii kya mail chal raha hai");
    }

}
