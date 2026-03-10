package com.divine.jouranalApp.scheduler;


import com.divine.jouranalApp.Scheduler.UserSceduler;
import com.divine.jouranalApp.service.UserEntryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserSchedulerTests {

    @Autowired
    private UserSceduler userSceduler;

    @Test
    public void testFetchUsersAndSendSaMail()
    {
        userSceduler.fetchUsersAndSendSaMail();
    }
}
