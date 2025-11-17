package com.tnsif.IOC.DI.Qualifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DiIocQualifier{

	public static void main(String[] args) {
		ConfigurableApplicationContext var = SpringApplication.run(DiIocQualifier.class, args);
		Customer c = var.getBean(Customer.class);
		c.order();
	}

}