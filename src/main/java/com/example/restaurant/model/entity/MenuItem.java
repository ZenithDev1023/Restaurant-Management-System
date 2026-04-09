package com.example.restaurant.model.entity;

import java.util.Set;
import java.util.HashSet;

import com.example.restaurant.model.enums.MenuCategory;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu_item")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "menu_category", nullable = false)
    private MenuCategory category;

    @NotNull
    @Column(nullable = false)
    private double price;

    @Column(name = "preparation_time", nullable = false)
    private int preparationTime;

    @ElementCollection
    @CollectionTable(name = "menu_item_ingredients", joinColumns = @JoinColumn(name = "menu_item_id"))
    @Column(name = "ingredient")
    private Set<String> ingredients = new HashSet<>();

    @Column(name = "is_available", nullable = false)
    private boolean isAvailable;

    @Column(name = "times_ordered")
    private int timesOrdered = 0;


    @Override
    public String toString() {
        return String.format(
            "name: %s menu_category: %s, price: %.2f, preperation_time: %d, ingredients: %s, is_available: %s, times_ordered: %s",
            name, category, price, preparationTime, ingredients, isAvailable, timesOrdered 
        );
    }
}
