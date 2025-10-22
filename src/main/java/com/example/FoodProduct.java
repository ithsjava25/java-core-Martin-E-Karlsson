package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class FoodProduct extends Product implements Perishable, Shippable{
    private final LocalDate expirationDate;
    private final BigDecimal weight;

    public FoodProduct(UUID id, String name, Category category, BigDecimal price, LocalDate expirationDate,
                       BigDecimal weight) {
        this.id = id;
        this.name = name;
        this.category = category;
        if (price.doubleValue() > 0)
            this.price = price;
        else
            throw new IllegalArgumentException("Price cannot be negative.");
        this.expirationDate = expirationDate;
        if (weight.doubleValue() > 0)
            this.weight = weight;
        else
            throw new IllegalArgumentException("Weight cannot be negative.");


    }

    @Override
    public String productDetails() {
        return String.format("Food: %s, Expires: %s", name, expirationDate);
    }

    @Override
    public LocalDate expirationDate() {
        return expirationDate;
    }

    @Override
    public BigDecimal calculateShippingCost() {
        return BigDecimal.valueOf(weight() * 50);
    }

    @Override
    public double weight() {
        return weight.doubleValue();
    }
}
