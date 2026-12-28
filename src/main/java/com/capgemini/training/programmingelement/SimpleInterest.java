package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, time in years, and rate of interest.
 *
 * @author Shantanu
 * @since 22-12-2026
 */
public class SimpleInterest {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the Principal : ");
            int principal = scanner.nextInt();

            System.out.print("Enter the time in years : ");
            int time = scanner.nextInt();

            System.out.print("Enter the rate of interest : ");
            float rateOfInterest = scanner.nextFloat();

            float simpleInterest = (float) principal * (float) time * rateOfInterest;
            System.out.printf("The final interest amount is : %.2f%n", simpleInterest);
        }
    }
}
