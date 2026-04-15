package com.gurjeet.demoSpringJDBC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoSpringJdbcApplication {

	public static void main(String[] args) {
	ApplicationContext context = SpringApplication.run(DemoSpringJdbcApplication.class, args);

		System.out.println("hello world");
	}
}
