package com.classandobject;

//1.Program to Display Employee Details
//Problem Statement: Write a program to create an Employee class with attributes
//        name, id, and salary. Add a method to display the details
public class Employee {
    private String name;
    private String id;
    private String salary;

    public Employee(String name, String id, String salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    public String getName()   { return name; }
    public int    getid()     { return id; }
    public double getSalary() { return salary; }


    public void setName(String name)     { this.name   = name; }
    public void setId(int id)            { this.id     = id; }
    public void setSalary(double salary) { this.salary = salary; }

    public void Details() {
        System.out.println("Employee Details:");
        System.out.println("  Name   : " + name);
        System.out.println("  ID     : " + id);
        System.out.printf("  Salary : ", salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul Sharma",1, 75000);
        Employee e2 = new Employee("Priya Mehta", 1, 90000);

        System.out.println("Details of the Employee 1");
        e1.Details();

        System.out.println("\nDetails o the  Employee 2 ");
        e2.Details();
    }
}



