package com.example.restaurant.model.entity;

import java.util.Set;
import java.time.LocalDateTime;
import java.util.HashSet;

import com.example.restaurant.model.enums.MenuCategory;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
    name = "menu_items",
    indexes = {
        @Index(name = "name_idx", columnList = "name"),
        @Index(name = "category_idx", columnList = "menu_category"),
        @Index(name = "price_idx", columnList = "price"),
        @Index(name = "prep_time_idx", columnList = "preparation_time"),
        @Index(name = "availability_idx", columnList = "is_available"),
        @Index(name = "orders_idx", columnList = "times_ordered"),
        @Index(name = "creation_time_idx", columnList = "created_at"),
        @Index(name = "updated_time_idx", columnList = "updated_at"),
    }
)
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "menu_category", nullable = false)
    private MenuCategory category;

    @NotNull(message = "Price is required")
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

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


    @Override
    public String toString() {
        return String.format(
            "name: %s menu_category: %s, price: %.2f, preperation_time: %d, ingredients: %s, is_available: %s, times_ordered: %s",
            name, category, price, preparationTime, ingredients, isAvailable, timesOrdered 
        );
    }
}
