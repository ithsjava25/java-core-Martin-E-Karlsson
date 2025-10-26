package com.example;

import java.time.LocalDate;
import java.util.Objects;

public interface Perishable {
    LocalDate expirationDate();

    default boolean isExpired(){
        return !expirationDate().isAfter(LocalDate.now());
    }
}
