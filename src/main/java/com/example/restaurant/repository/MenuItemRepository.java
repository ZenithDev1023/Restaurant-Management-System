package com.example.restaurant.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurant.model.entity.MenuItem;
import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.enums.MenuCategory;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    
    Optional<MenuItem> findByName(String name);

    void deleteByCategory(MenuCategory category);
    void deleteByPrice(double price);
    void deleteByPreparationTime(int preparationTime);
    void deleteByIngredients(Set<String> ingredients);
    void deleteByIsAvailable(boolean isAvailable);
    void deleteByTimesOrdered(int timesOrdered);

    boolean existsByName(String name);
    boolean existsByCategory(MenuCategory category);
    boolean existsByPrice(double price);

    List<MenuItem> findByCategory(MenuCategory category);
    List<MenuItem> findByPrice(double price);
    List<MenuItem> findByPreparationTime(int preparationTime);
    List<MenuItem> findByIsAvailable(boolean isAvailable);
    List<MenuItem> findByTimesOrdered(int timesOrdered);


    // Order Service
    List<Order> findByIngredients(Set<String> ingredients);
}
