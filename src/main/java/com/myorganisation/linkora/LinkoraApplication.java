package com.myorganisation.linkora;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LinkoraApplication {

	public static void main(String[] args) {
		SpringApplication.run(LinkoraApplication.class, args);
	}

}
