package com.IOC.DI.Autowired;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DiIocAutowired {

	public static void main(String[] args) {
		ConfigurableApplicationContext var = SpringApplication.run(DiIocAutowired.class, args);
		
		Customer1 c1 = var.getBean(Customer1.class);
		c1.show();
	}

}
