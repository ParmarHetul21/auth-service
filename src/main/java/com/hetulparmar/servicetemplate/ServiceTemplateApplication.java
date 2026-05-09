package com.hetulparmar.servicetemplate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ServiceTemplateApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceTemplateApplication.class, args);
	}

}
