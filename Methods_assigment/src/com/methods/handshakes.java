package com.methods;
//Create a program to find the maximum number of handshakes among students.
//Hint =>
//a. Get integer input for the numberOfStudents variable.
//b. Use the combination = (n * (n - 1)) / 2 formula to calculate the maximum number of
//possible handshakes.
//c. Write a method to use the combination formulae to calculate the number of handshakes
//d. Display the number of possible handshakes.
import java.util.Scanner;
public class handshakes {
    public static void Hands(double s) {
        double shakes = ((s * (s - 1)) - 2);
        System.out.println("Total no of handshakes is :- " + shakes);
    }


    static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        System.out.println("total no of students ");
        int s = s1.nextInt();
        Hands(s);
    }
}

