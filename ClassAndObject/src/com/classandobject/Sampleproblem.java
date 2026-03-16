package com.classandobject;
//Sample Program 1: Food Delivery App
//Real-World Analogy
//Imagine a food delivery app like Swiggy or Uber Eats. The app deals with restaurants, and
//each restaurant has specific details like its name, location, and the food items it serves.
//        Step 1: Define the Class
//The Restaurant class represents the blueprint for creating restaurant objects.
// Class Definition
public class Restaurant {
    // Fields (Attributes)
    private String name;
    private String location;
    private String[] foodItems;
    // Constructor
    public Restaurant(String name, String location, String[] foodItems) {
        this.name = name;
        this.location = location;
        this.foodItems = foodItems;
    }
    // Method to display restaurant details
    public void displayDetails() {
        System.out.println("Restaurant Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Food Items: ");
        for (String item : foodItems) {
            System.out.println("- " + item);
        }
    }
    // Method to check if a food item is available
    public boolean isFoodAvailable(String food) {
        for (String item : foodItems) {
            if (item.equalsIgnoreCase(food)) {
                return true;
            }
        }
        return false;
    }
}
//Step 2: Create Objects from the Class
//Use the class to create specific restaurant objects.
// Main Class to Test
public class Main {
    public static void main(String[] args) {
// Define food items for restaurants
        String[] foodItems1 = {"Pizza", "Pasta", "Burger"};
        String[] foodItems2 = {"Sushi", "Ramen", "Tempura"};
// Create Restaurant objects
        Restaurant restaurant1 = new Restaurant("Italian Delight", "Downtown", foodItems1);
        Restaurant restaurant2 = new Restaurant("Tokyo Treats", "Uptown", foodItems2);
// Display details of each restaurant
        System.out.println("=== Restaurant 1 ===");
        restaurant1.displayDetails();
        System.out.println("\n=== Restaurant 2 ===");
        restaurant2.displayDetails();
// Check food availability
        System.out.println("\nChecking Food Availability:");
        System.out.println("Is Pasta available in Italian Delight? " +
                restaurant1.isFoodAvailable("Pasta"));
        System.out.println("Is Sushi available in Italian Delight? " +
                restaurant1.isFoodAvailable("Sushi"));
    }
}

