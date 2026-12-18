package org.formation.domain.model;

import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class Coffee {

    private Long id;
    private String name;
    private int price;
    private final List<Review> reviews = new ArrayList<>();

    private Coffee(@Nullable Long id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public static Coffee newCoffee(String name, int price) {
        return new Coffee(null, name, price);
    }

    public static Coffee restore(Long id, String name, int price, List<Review> reviews) {
        Coffee coffee = new Coffee(id, name, price);
        coffee.reviews.addAll(reviews);
        return coffee;
    }

    public void rename(String name) {
        this.name = name;
    }

    public void changePrice(int price) {
        this.price = price;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public String getName() {
        return name;
    }
    public int getPrice() {
        return price;
    }
    public @Nullable Long getId() {
        return id;
    }

    public List<Review> getReviews() {
        return List.copyOf(reviews);
    }
}
