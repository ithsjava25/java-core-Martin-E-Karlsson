package com.example;

import java.util.*;
import java.math.BigDecimal;
import java.util.stream.Collectors;

public class Warehouse {
    private static final Map<String, Warehouse> CACHE = new HashMap<>();
    private static final Set<UUID> changedProducts = new HashSet<>();

    private final List<Product> products = new ArrayList<>();
    private final String name;

    private Warehouse(String name) {
        this.name = name;
    }

    public static Warehouse getInstance(String name) {
        return CACHE.computeIfAbsent(name, Warehouse::new);
    }

    public static Warehouse getInstance() {
        return CACHE.computeIfAbsent("DefaultWarehouse", Warehouse::new);
    }

    public void addProduct(Product product) {
        if (product != null) {
            for (Product p : products)
                if (p.uuid() == product.uuid())
                    throw new IllegalArgumentException(
                            "Product with that id already exists, use updateProduct for updates.");
            products.add(product);
        } else
            throw new IllegalArgumentException("Product cannot be null.");
    }

    public List<Product> getProducts() {
        return List.copyOf(products);
    }

    public Optional<Product> getProductById(UUID id) {
        return products.stream()
                .filter(product -> product.uuid()==id)
                .findFirst();
    }

    public void updateProductPrice(UUID id, BigDecimal price) {
        products.stream()
                .filter(product -> product.uuid()==id)
                .findFirst()
                .ifPresentOrElse(product -> product.price(price),
                        () -> {
                    throw new NoSuchElementException("Product not found with id: " + id);}
                );
        changedProducts.add(id);
    }

    public static Set<UUID> getChangedProducts() {
        return changedProducts;
    }

    public List<Perishable> expiredProducts() {
        return products.stream()
                .filter(product -> product instanceof Perishable)
                .map(product -> (Perishable) product)
                .filter(Perishable::isExpired)
                .toList();
    }

    public List<Shippable> shippableProducts() {
        return products.stream()
                .filter(product -> product instanceof Shippable)
                .map(product -> (Shippable) product)
                .toList();
    }

    //remove(UUID): remove the matching product if present.
    public void remove(UUID id) {
        products.stream()
                .filter(product -> product.uuid() == id)
                .findFirst()
                .ifPresent(products::remove);
    }

    public void clearProducts(){
        products.clear();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public Map<Category, List<Product>> getProductsGroupedByCategories() {
        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        TreeMap::new,
                        Collectors.mapping(
                                product -> product,
                                Collectors.toList())));
    }
}
