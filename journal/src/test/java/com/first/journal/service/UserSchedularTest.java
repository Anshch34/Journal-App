package com.first.journal.service;


import com.first.journal.Service.EmailService;
import com.first.journal.schedular.UserSchedular;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserSchedularTest {

    @Autowired
    private UserSchedular userSchedular;
    @Test
    public void testFetchUserSchedular() {
       userSchedular.fetchUserAndSendMail();
    }

}
