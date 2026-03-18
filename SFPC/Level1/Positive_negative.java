import java.util.Scanner;

public class Positive_negative {
    public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();

        
            if (number > 0) {
                System.out.println("Positive");
            } 
        
            else if (number < 0) {
                System.out.println("Negative");
            } 
                    else {
                System.out.println("Zero");
            }
        } else {
            System.out.println("Error: Please enter a valid integer.");
        }

        scanner.close();
    }
}