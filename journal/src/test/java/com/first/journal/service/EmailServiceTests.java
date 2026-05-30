package com.first.journal.service;


import com.first.journal.Service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;
    @Test
    public void testEmailService() {
        emailService.sendEmail("endlessak6892@gmail.com", "Testing", "This is a test email");
    }

}
