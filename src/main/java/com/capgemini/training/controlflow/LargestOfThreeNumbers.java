package com.capgemini.training.controlflow;
import java.util.Scanner;

public class LargestOfThreeNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            int a = scanner.nextInt();

            System.out.print("Enter the second number: ");
            int b = scanner.nextInt();

            System.out.print("Enter the third number: ");
            int c = scanner.nextInt();

            int largest = a;
            if (b > largest) {
                largest = b;
            }
            if (c > largest) {
                largest = c;
            }

            System.out.println("The largest number is: " + largest);
        }
    }
}
