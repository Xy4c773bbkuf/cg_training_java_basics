package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature from Fahrenheit to Celsius.
 *
 * @author Shantanu
 * @since 22-12-2026
 */
public class FahrenheitToCelsius {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter temperature in Fahrenheit : ");
            double fahrenheit = scanner.nextDouble();

            double celsius = (fahrenheit - 32) * 5 / 9;
            System.out.printf("The temperature in Celsius is : %.2f%n", celsius);
        }
    }
}
