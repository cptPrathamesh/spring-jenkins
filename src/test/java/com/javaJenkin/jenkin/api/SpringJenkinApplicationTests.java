package com.javaJenkin.jenkin.api;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SpringJenkinApplicationTests {
	
	public static Logger logger=LoggerFactory.getLogger(SpringJenkinApplicationTests.class);

	@Test
	public void contextLoads() {
		logger.info("Testcase Executing");
		assertEquals(true,true);
		
	}

}
