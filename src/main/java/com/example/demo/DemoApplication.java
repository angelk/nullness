package com.example.demo;

import org.jspecify.annotations.Nullable;

public class DemoApplication {

	public static void main(String[] args) {
		System.out.println("Runnign :)");
	}

	void test(@Nullable String a) {
		if (a != null) {
			System.out.println(a.length());
		}
	}
}
