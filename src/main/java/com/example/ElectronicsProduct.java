package com.example;

import java.math.BigDecimal;
import java.util.UUID;

public class ElectronicsProduct extends Product implements Shippable{
    private final int warrantyMonths;
    private final BigDecimal weight;

    public ElectronicsProduct(UUID id, String name, Category category, BigDecimal price, int warrantyMonths,
                              BigDecimal weight) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        if (warrantyMonths > 0)
            this.warrantyMonths = warrantyMonths;
        else
            throw new IllegalArgumentException("Warranty months cannot be negative.");
        this.weight = weight;
    }

    @Override
    public BigDecimal calculateShippingCost() {
        return BigDecimal.valueOf(weight.compareTo(BigDecimal.valueOf(5.0)) > 0 ? 128 : 79);
    }

    @Override
    public double weight() {
        return weight.doubleValue();
    }

    @Override
    public String productDetails() {
        return String.format("Electronics: %s, Warranty: %d months", name, warrantyMonths);
    }
}
