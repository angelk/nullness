package com.example.demo;

import javax.management.RuntimeErrorException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.a.test2;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		test2 t = new test2();
		t.test("test");


		// t.test(null);


		SpringApplication.run(DemoApplication.class, args);
	}

}
