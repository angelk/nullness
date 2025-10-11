package com.example.demo.a;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

class a {
    @NonNull String test(@Nullable String name) {
        return name.length() + " chars";
    }
}
