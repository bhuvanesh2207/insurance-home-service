package com.insurance.homeInc_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class HomeIncServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HomeIncServiceApplication.class, args);
	}

}
