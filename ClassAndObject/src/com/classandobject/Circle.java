package com.classandobject;
//Program to Compute Area of a Circle
//Problem Statement: Write a program to create a Circle class with an attribute
//        radius. Add methods to calculate and display the area and circumference of the circle.

public class Circle {
    private double radius ;
    public Circle(radius ){
        this.radius = radius;
    }
    public  double getradius()
    {return radius; }
    public void   setRadius(double r)
    { this.radius = r;}

        public double setradius()
    {double radius = r;
    return r;}

    public class Circumferenceformula(){
        double circumference = (2*3.14*r)
    }
    public class Areaformula(){
        double circumference = (r*3.14*r)
    public void Details() {
        System.out.println("Circle Details:");
        System.out.printf("  Radius ", radius);
        System.out.printf("  Area:" Areaformula());
        System.out.printf("  Circumference   :", Circumferenceformula())
    }
        public static void main(String[] args) {
            Circle c1 = new Circle(7.0);
            Circle c2 = new Circle(3.5);}
        System.out.println("Circle 1 value");
        c1.Details();

        System.out.println("\n Circle 2 value");
        c2.Details();
}
