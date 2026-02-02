package com.shopping.groceryCart.model;

import jakarta.persistence.*;

@Entity
@Table(name = "food")
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    public Food() {}

    public Food(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
