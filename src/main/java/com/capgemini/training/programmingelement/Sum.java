package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the sum of two user-provided integers.
 *
 * @author Shantanu
 * @since 22-12-2026
 */
public class Sum {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the first number : ");
            int firstNumber = scanner.nextInt();

            System.out.print("Enter the second number : ");
            int secondNumber = scanner.nextInt();

            System.out.println("Here's the sum : " + (firstNumber + secondNumber));
        }
    }
}
