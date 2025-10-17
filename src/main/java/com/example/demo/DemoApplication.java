package com.example.demo;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@NonNull
public class DemoApplication {

	public static void main(String[] args) {
		System.out.println("Runnign :)");
	}

	Object findByUsername(@Nullable String name) {
		if (name == null) {
			name = "test";
		}

		System.out.println(
			"Username lenght" + name.length()
		);

		return null;
	}

}
