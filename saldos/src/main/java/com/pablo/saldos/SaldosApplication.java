package com.pablo.saldos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SaldosApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaldosApplication.class, args);
	}

}
