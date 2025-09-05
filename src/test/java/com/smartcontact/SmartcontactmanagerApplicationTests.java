package com.smartcontact;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.smartcontact.services.EmailService;

@SpringBootTest
class SmartcontactmanagerApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private EmailService service;

	@Test
	void sendEmailTest(){
		service.sendEmail("aritramondal7099@gmail.com", "just testing email service once again", "this is scm project working on email service");
	}

}
