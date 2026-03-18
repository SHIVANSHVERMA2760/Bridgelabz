import java.util.Scanner;
public class Above18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your age: ");
        
       
	   
        if (scanner.hasNextInt()) {
            int age = scanner.nextInt();
            
       
            if (age >= 18) {
                System.out.println("You are eligible to vote.");
            } else if (age < 0) {
                System.out.println("Invalid age entered.");
            } else {
                System.out.println("You are not eligible to vote yet.");
                System.out.println("You need to wait " + (18 - age) + " more year(s).");
            }
        } else {
            System.out.println("Please enter a valid whole number for age.");
        }
        
        scanner.close();
    }
}