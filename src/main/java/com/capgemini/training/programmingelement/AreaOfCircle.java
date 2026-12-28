package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the area of a circle from a user-provided radius.
 *
 * @author Shantanu
 * @since 22-12-2026
 */
public class AreaOfCircle {

    private static final double PI = 3.14;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the Radius : ");
            double radius = scanner.nextDouble();

            double area = PI * radius * radius;
            System.out.printf("The Area of Circle is : %.2f%n", area);
        }
    }
}
