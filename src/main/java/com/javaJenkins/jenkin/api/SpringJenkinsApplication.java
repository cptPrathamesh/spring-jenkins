package com.javaJenkins.jenkin.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;

public class SpringJenkinsApplication {

	public static Logger logger=LoggerFactory.getLogger(SpringApplication.class);
	
	public void intt() {
		logger.info("Application Strated...");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		logger.info("Application Strated...");
		SpringApplication.run(SpringJenkinsApplication.class, args);

	}

}
