package com.restaurant.common;

public class Dish {
    private Long id;
    private String name;
    private Double price;
    private boolean isAvailable;

    public Dish(Long id, String name, Double price, boolean isAvailable) {
        this.id = id;
        this.price = price;
        this.name = name;
        this.isAvailable = isAvailable;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Long getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
