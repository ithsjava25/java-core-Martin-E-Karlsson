package com.example;

import java.math.BigDecimal;
import java.util.UUID;

public abstract class Product {
    protected UUID id;
    protected String name;
    protected Category category;
    protected BigDecimal price;

    public UUID uuid() {
        return id;
    }

    public String name() {
        return name;
    }

    public Category category() {
        return category;
    }

    public BigDecimal price() {
        return price;
    }

    public void price(BigDecimal price) {
        this.price = price;
    }

    public abstract String productDetails();
}
