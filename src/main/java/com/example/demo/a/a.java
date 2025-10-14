package com.example.demo.a;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import lombok.val;

class a {
    @NonNull String test(@Nullable String name) {
        return name.length() + " chars";
    }
}
