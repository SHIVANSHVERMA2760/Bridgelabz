package com.methods;
//Write a program to check whether a number is positive, negative, or zero.
//        Hint => Get integer input from the user. Write a Method to return -1 for negative number, 1
//        for positive number and 0 if number is zero
import java.util.Scanner;
public class Evenodd {
  public static void integers(int number){
    if (number > 0) {
        return 1;
    }
    else if (number < 0)
    {
        return -1;
    }
    else {
        return 0;
    }
}
    public static void main(String[] args) {

        Scanner n = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = n.nextInt();
        int result = integers( number);
        if (result == 1) {
            System.out.println(number + " is Positive");
        } else if (result == -1) {
            System.out.println(number + " is Negative");
        } else {
            System.out.println(number + " is Zero");
        }

         n.close();
    }

}

