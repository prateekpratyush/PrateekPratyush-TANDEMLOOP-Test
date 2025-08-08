// With a single integer input a, print the first a odd numbers, separated by commas.

// Examples:

// input: 1 → output: 1

// input: 2 → output: 1, 3

// input: 4 → output: 1, 3, 5, 7

import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();

        int count = 0;
        int num = 1;

        while (count < a) {
            System.out.print(num);
            count++;
            num += 2;
            if (count < a) {
                System.out.print(", ");
            }
        }

        sc.close();
    }
}
