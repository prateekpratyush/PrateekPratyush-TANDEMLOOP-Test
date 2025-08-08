//  Problem-1 (Create a small calculator which performs operations such as 
//  Addition, Subtraction, Multiplication and Division using class.
//  Calculator inputs :> ‘a’, ‘b’ and ‘type of operation’
//  Datatype :> ‘a’ = double, ‘b’ = double, ‘type of operation’ = string)

import java.util.Scanner;

public class Problem1 {

    public static void calculate(double a, double b, String operation) {
        switch (operation.toLowerCase()) {
            case "add":
                System.out.println("Result: " + (a + b));
                break;

            case "subtract":
                System.out.println("Result: " + (a - b));
                break;

            case "multiply":
                System.out.println("Result: " + (a * b));
                break;

            case "divide":
                if (b == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                } else {
                    System.out.println("Result: " + (a / b));
                }
                break;

            default:
                System.out.println("Error: Invalid operation. Please use add, subtract, multiply, or divide.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String operation = sc.next();

        calculate(a, b, operation);

        sc.close();
    }
}
