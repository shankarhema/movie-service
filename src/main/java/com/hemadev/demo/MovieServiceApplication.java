package com.hemadev.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class MovieServiceApplication {

	static {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC")); // or "Asia/Kolkata"
		System.setProperty("user.timezone", "UTC");
	}


	public static void main(String[] args) {

		SpringApplication.run(MovieServiceApplication.class, args);
	}

}
