import java.util.Scanner;

public class NNS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        
      
        if (scanner.hasNextDouble()) {
            double input = scanner.nextDouble();
            
                  if (input >= 1 && input == (int)input) {
                int n = (int)input;
                
      
                long sum = (long) n * (n + 1) / 2;
                
                System.out.println("The sum of " + n + " natural numbers is " + sum);
            } else {
      
                if (input == (int)input) {
                    System.out.println("The number " + (int)input + " is not a natural number");
                } else {
                    System.out.println("The number " + input + " is not a natural number");
                }
            }
        } else {
            String invalidInput = scanner.next();
            System.out.println("The input '" + invalidInput + "' is not a valid number");
        }
        
        scanner.close();
    }
}