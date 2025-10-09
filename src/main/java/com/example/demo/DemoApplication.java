package com.example.demo;

import javax.management.RuntimeErrorException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.a.test2;
import com.example.demo.a.test3;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		test3 test = new test3();

		test.test("test");


		SpringApplication.run(DemoApplication.class, args);
	}
}
