package com.taxievatech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AxievatechApplication {

	public static void main(String[] args) {
		SpringApplication.run(AxievatechApplication.class, args);
	}

}
