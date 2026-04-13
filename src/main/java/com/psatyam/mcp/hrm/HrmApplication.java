package com.psatyam.mcp.hrm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class HrmApplication {

	public static void main(String[] args) {
		SpringApplication.run(HrmApplication.class, args);
	}

	public record Conference(String name, Integer year, List<Session> sessionsList) {}

	public record Session(String title, String day, String time, String[] speakers) {}

}
