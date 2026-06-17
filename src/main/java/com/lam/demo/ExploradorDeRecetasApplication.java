package com.lam.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = { "com.lam.demo", "com.lam.controladores" })
public class ExploradorDeRecetasApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExploradorDeRecetasApplication.class, args);
	}

}
