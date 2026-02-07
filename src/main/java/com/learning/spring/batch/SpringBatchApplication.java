package com.learning.spring.batch;

import org.springframework.beans.BeansException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

/**
 *  Spring Batch 
 *  	- @EnableBatchProcessing : is NOT required in Spring Boot 3+ - it will not allow job to start on launch
 *  	
 */
@SpringBootApplication
//@EnableBatchProcessing
public class SpringBatchApplication implements CommandLineRunner, ApplicationContextAware {

	private ApplicationContext applicationContext;
	
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBatchApplication.class, args);
	}


	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		
		this.applicationContext = applicationContext;
	}


	@Override
	public void run(String... args) throws Exception 
	{
		String componentName = args[0];
		
		Dispatcher dispathcher = this.applicationContext.getBean(componentName, Dispatcher.class);
		dispathcher.run(args);
		
	}

}
