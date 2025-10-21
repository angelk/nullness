package com.example.demo;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@NonNull
public class DemoApplication {

	public static void main(String[] args) {
		// stuff
	}

	Object findByUsername(@Nullable String name) {
		if (name == null) {
			name = "test";
		}

		System.out.println(
			"Username length" + name.length()
		);

		return null;
	}

}
