package com.iprody.crm.inquiry_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Inquiry Service application.
 * This class sets up and runs the Spring Boot application for the Inquiry Service.
 * The application configuration and initialization are managed through the
 * {@code SpringApplication.run} method, which bootstraps the Spring context
 * and starts the embedded server.
 * This class is marked with {@code @SpringBootApplication}, which is a convenience annotation
 * that includes several others: {@code @Configuration}, {@code @EnableAutoConfiguration}, and
 * {@code @ComponentScan}. Together, these annotations activate Spring Boot's auto-configuration
 * and component scanning features, enabling the detection and configuration of components within the package.
 */
@SpringBootApplication
public class InquiryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InquiryServiceApplication.class, args);
	}

}
