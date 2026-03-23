package com.gla.Delivery;
public class Main
{
    public static void processOrder(FoodItem item) 
	{
        item.getItemDetails();
        double total = item.calculateTotalPrice();
        double discount = ((Discountable) item).applyDiscount();
        System.out.println("Price: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Total Price: " + (total - discount));
    }
    public static void main(String[] args) 
	{
        Fooditem f1 = new VegItem("paratha", 2200, 7);
        Fooditem f2 = new NonVegItem("Chicken", 800, 8);
        processOrder(f1);
        processOrder(f2);
    }
}