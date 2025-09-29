package CLI;

import java.util.Scanner;

public class CLI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String ans;
        
        do {
            System.out.println("Welcome to my calculator");
            System.out.println("1. Multiplication");
            System.out.println("2. Addition");
            System.out.println("3. Subtraction");
            System.out.println("4. Modulus");
            System.out.println("5. Division");
            System.out.print("Enter your choice (1-5): ");
            
            int choice = scanner.nextInt();
            System.out.println("You selected option: " + choice);
            System.out.print("Enter your first number: ");
            int num1 = scanner.nextInt();
            System.out.print("Enter your second number: ");
            int num2 = scanner.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Result: " + (num1 * num2));
                    break;
                case 2:
                    System.out.println("Result: " + (num1 + num2));
                    break;
                case 3:
                    System.out.println("Result: " + (num1 - num2));
                    break;
                case 4:
                    System.out.println("Result: " + (num1 % num2));
                    break;
                case 5:
                    System.out.println("Result: " + (num1 / num2));
                    break;
                default:
                    System.out.println("You have entered an invalid choice");
            }
            
            System.out.print("Do you want to continue? y/n: ");
            ans = scanner.next();
            
        } while (ans.equals("y"));
        
        System.out.println("Thank you for using the calculator!");
        scanner.close();
    }
}