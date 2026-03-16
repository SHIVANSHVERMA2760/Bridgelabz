package com.classandobject;

public class item {
    private int itemCode;
    private String itemName;
    private double price;

    public Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }
    public int    getitemCode()
    { return itemCode;
    }
    public String getitemName()
    { return itemName;
    }
    public double getprice()
    { return price;
    }

    public void Details() {
        System.out.println("Item Details:");
        System.out.println("  Item Code is " + itemCode);
        System.out.println("  Item Name is " + itemName);
        System.out.printf ("  Price is", price);
}
    public double TotalCost(int quantity) {
        return price * quantity;
    }
    public static void main(String[] args) {
        item item1 = new item(1001, "chips",50);
        item item2 = new item(1002, "choclate, rice, sake, choco chips"  250);
        item item3 = new item(1003, "bottle, biscuits, namkeen", 100);

        System.out.println("================== Item 1 ==================");
        item1.Details();
        int quantity1 = 3;
        System.out.printf("  Total Cost for  qty1", item1.TotalCost(quantity1));

        System.out.println("==================== Item 2====================== ");
        item2.Details();
        int quantity2 = 5;
        System.out.printf("  Total Cost for ", quantity2, item2.TotalCost(quantity2));

        System.out.println("============ ===========Item 3 ====================");
        item3.Details();
        int quantity3 = 10;
        System.out.printf("  Total Cost for ", quantity3, item3.TotalCost(quantity3));
    }
}
}
