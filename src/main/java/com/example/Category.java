package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * The Category class creates a static map which adds a new value object instances used to define the category of a
 * product.
 */
public final class Category implements Comparable<Category>{
    // A static map which holds an instance of every category
    private final static Map<String, Category> CACHE = new HashMap<>();
    // The immutable name of a category
    private final String name;

    /**
     * Private constructor called upon by the Category factory to set the name.
     * @param name The name of the new category
     */
    private Category (String name) {
        this.name = name;
    }

    /**
     * The factory called upon when creating a new Category. The name is checked to not be blank or null otherwise an
     * Illegal Argument Exception is thrown. Then the name is normalized to be initialized by a capital letter.
     * Then if the category does not exist a new one is created via the private constructor and added to the CACHE map.
     * Otherwise, if the category already exists, the value of the existing category is returned.
     * @param name The name of the called upon to be created or retrieved
     * @return The value in the map corresponding to the key with the category name which is a Category instance
     */
    public static Category of(String name) {
        if (name == null)
            throw new IllegalArgumentException("Category name can't be null");
        else if (name.isBlank())
            throw new IllegalArgumentException("Category name can't be blank");
        else
            name = name.trim().substring(0,1).toUpperCase() +
                    name.trim().substring(1);
        return CACHE.computeIfAbsent(name, Category::new);
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Category other) {
        return this.name.compareTo(other.name);
    }

}
