package com.example;

import java.util.HashMap;
import java.util.Map;

public final class Category {
    private final static Map<String, Category> CACHE = new HashMap<>();
    private final String name;

    private Category (String name) {
        if (name == null)
            throw new IllegalArgumentException("Category name can't be null");
        else if (name.isBlank())
            throw new IllegalArgumentException("Category name can't be blank");
        else
            this.name = name.trim().substring(0,1).toUpperCase() +
                    name.trim().substring(1);
    }

    public static Category of(String name) {
        return CACHE.computeIfAbsent(name, Category::new);
    }

    public String getName() {
        return name;
    }
}
