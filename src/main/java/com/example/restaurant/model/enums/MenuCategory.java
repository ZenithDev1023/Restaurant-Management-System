package com.example.restaurant.model.enums;

import lombok.Getter;

@Getter
public enum MenuCategory {
    
    APPETIZER("Appetizer", "Small plates before main course", "Wings, Spring Rolls, Nachos, Calamari"),
    SOUP("Soup", "Hot or cold soups", "Tomato Soup, Clam Chowder, Miso"),
    SALAD("Salad", "Greens and vegetable dishes", "Caesar Salad, Garden Salad, Greek Salad"),
    MAIN_COURSE("Main_Course", "Entrees, the main dish", "Steak, Pasta, Burger, Fish & Chips"),
    SIDE_DISH("Side_Dish", "Accompaniments to mains", "Fries, Rice, Vegetables, Bread"),
    PIZZA("Pizza", "Pizza category (popular enough to separate)", "Margherita, Pepperoni, Veggie"),
    BURGER("Burger", "Burgers and sandwiches", "Cheeseburger, Chicken Sandwich, Club"),
    SEAFOOD("Seafood", "Fish and seafood dishes", "Salmon, Shrimp, Lobster"),
    VEGETARIAN("Vegetarian", "Meat-free main options", "Veggie Burger, Tofu Stir-fry"),
    DESSERT("Dessert", "Sweet dishes after meal", "Cheesecake, Ice Cream, Brownie"),
    BEVERAGE("Beverage", "Non-alcoholic drinks", "Soda, Juice, Coffee, Tea"),
    ALCOHOLIC_BEVERAGE("Alcoholic_Beverage", "Drinks with alcohol", "Beer, Wine, Cocktails"),
    KIDS_MENU("Kids_Menu", "Smaller portions for children", "Chicken Tenders, Mini Burger, Mac & Cheese"),
    BREAKFAST("Breakfast", "Morning meals (if restaurant serves breakfast)", "Pancakes, Omelette, Avocado Toast"),
    BRUNCH("Brunch", "Late morning / early afternoon", "Eggs Benedict, Waffles"),
    SPECIAL("Special", "Daily or seasonal specials", "Chef's Special, Limited Time Offer");


    private String category;
    private String description;
    private String example;

    MenuCategory(String category, String description, String example) {
        this.category = category;
        this.description = description;
        this.example = example;
    }
    
}
