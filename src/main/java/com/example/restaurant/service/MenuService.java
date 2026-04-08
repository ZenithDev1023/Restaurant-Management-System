package com.example.restaurant.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.restaurant.model.entity.MenuItem;
import com.example.restaurant.model.enums.MenuCategory;
import com.example.restaurant.repository.MenuItemRepository;

@Service
public class MenuService {
    
    private MenuItemRepository menuItemRepository;

    @Autowired
    public MenuService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Optional<MenuItem> getByName(String name) {
        return menuItemRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<MenuItem> getByCategory(MenuCategory category) {
        return menuItemRepository.findByCategory(category);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<MenuItem> getByPrice(double price) {
        return menuItemRepository.findByPrice(price);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<MenuItem> getByPreperationTime(int preperationTime) {
        return menuItemRepository.findByPreperationTime(preperationTime);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<MenuItem> getByIngredients(Set<String> ingredients) {
        return menuItemRepository.findByIngredients(ingredients);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<MenuItem> getByIsAvailable(boolean isAvailable) {
        return menuItemRepository.findByIsAvailable(isAvailable);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<MenuItem> getByTimesOrdered(int timesOrdered) {
        return menuItemRepository.findByTimesOrdered(timesOrdered);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public MenuItem updateMenuItem(MenuItem updatedMenuItem) {
        MenuItem item = menuItemRepository
            .findByName(updatedMenuItem.getName())
            .orElseThrow(() -> new RuntimeException("Menu item not found"));
        
        item.setName(updatedMenuItem.getName());
        item.setCategory(updatedMenuItem.getCategory());
        item.setPrice(updatedMenuItem.getPrice());
        item.setPreperationTime(updatedMenuItem.getPreperationTime());
        item.setIngredients(updatedMenuItem.getIngredients());
        item.setAvailable(updatedMenuItem.isAvailable());
        item.setTimesOrdered(updatedMenuItem.getTimesOrdered());

        return item;
    }


    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByName(String name) {
        return menuItemRepository.existsByName(name);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByCategory(MenuCategory category) {
        return menuItemRepository.existsByCategory(category);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByPrice(double price) {
        return menuItemRepository.existsByPrice(price);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByCategory(MenuCategory category) {
        menuItemRepository.deleteByCategory(category);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByPrice(double price) {
        menuItemRepository.deleteByPrice(price);

    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByPreperationTime(int preperationTime) {
        menuItemRepository.deleteByPreperationTime(preperationTime);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByIngredients(Set<String> ingredients) {
        menuItemRepository.deleteByIngredients(ingredients);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByIsAvailable(boolean isAvailable) {
        menuItemRepository.deleteByIsAvailable(isAvailable);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByTimesOrdered(int timesOrdered) {
        menuItemRepository.deleteByTimesOrdered(timesOrdered);
    }
 
}
