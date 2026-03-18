import java.util.Scanner;

public class Divisibleby5  {
    public static void main(String[] args) {
              Scanner input = new Scanner(System.in);

        System.out.print("Enter a number to check: ");
    
        if (input.hasNextInt()) {
            int number = input.nextInt();

                 if (number % 5 == 0) {
                System.out.println(number + " is divisible by 5.");
            } else {
                System.out.println(number + " is not divisible by 5.");
            }
        } else {
            System.out.println("Invalid input. Please enter a whole number.");
        }

              input.close();
    }
}