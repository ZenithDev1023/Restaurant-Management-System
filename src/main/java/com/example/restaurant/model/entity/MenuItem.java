package com.example.restaurant.model.entity;

import java.util.Set;

import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.Collate;

import com.example.restaurant.model.enums.MenuCategory;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
public class MenuItem {

    // Fields
    @Id
    private String name;

    @Column(name = "menu_category",  nullable = false)
    private MenuCategory category;

    @NotNull
    private double price;

    @Column(name = "preperation_time", nullable = false)
    private int preperationTime;

    @NotNull
    private Set<String> ingredients;

    @Column(name = "is_available", nullable = false)
    private boolean isAvailable;

    @Column(name = "times_ordered", nullable = false)
    private int timesOrdered;


    public MenuItem(String name, MenuCategory category, double price, int preperationTime, Set<String> ingredients, boolean isAvailable, int timesOrdered) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.preperationTime = preperationTime;
        this.ingredients = ingredients;
        this.isAvailable = isAvailable;
        this.timesOrdered = timesOrdered;
    }


    @Override
    public String toString() {
        return String.format(
            "name: %s menu_category: %s, price: %.2f, preperation_time: %d, ingredients: %s, is_available: %s, times_ordered: %s",
            name, category, price, preperationTime, ingredients, isAvailable, timesOrdered 
        );
    }
    
}
