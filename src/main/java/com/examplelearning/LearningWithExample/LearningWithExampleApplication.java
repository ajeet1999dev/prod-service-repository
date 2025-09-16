package com.examplelearning.LearningWithExample;

import com.examplelearning.LearningWithExample.service.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class LearningWithExampleApplication implements CommandLineRunner {

	private final DataService dataService;

	@Value("${my.variable}")
	private String myVariable;

	public static void main(String[] args) {
		SpringApplication.run(LearningWithExampleApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("The Data is: "+dataService.getData());
		System.out.println("My Variable is: "+myVariable);
	}
}
