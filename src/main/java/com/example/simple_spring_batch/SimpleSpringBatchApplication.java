package com.example.simple_spring_batch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SimpleSpringBatchApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleSpringBatchApplication.class, args);
	}

}
