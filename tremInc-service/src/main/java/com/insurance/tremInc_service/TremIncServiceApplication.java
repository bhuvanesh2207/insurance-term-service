package com.insurance.tremInc_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TremIncServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TremIncServiceApplication.class, args);
	}

}
