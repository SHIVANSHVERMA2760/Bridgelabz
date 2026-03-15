package com.methods;
//An athlete runs in a triangular park with sides provided as input by the user in meters. If the
//athlete wants to complete a 5 km run, then how many rounds must the athlete complete
//Hint =>
//a. Take user input for 3 sides of a triangle
//b. The perimeter of a triangle is the addition of all sides and rounds is distance/perimeter
//c. Write a Method to compute the number of rounds user needs to do to complete 5km run
import java.util.Scanner;
public class Athelete {
    static void triangle(double s1 , double  s2 , double  s3 ) {
        double sides = (s1+s2+s3);
        System.out.println(sides);
    }

    static void main() {
     Scanner n1 = new Scanner(System.in);
        System.out.println("value of side 1 ");
        int s1 = n1.nextInt();
        System.out.println("value of side 2");
        int s2 = n1.nextInt();
        System.out.println("value of  side 3 ");
        int s3 = n1.nextInt();
        triangle(s1,s2,s3);

    }
}
