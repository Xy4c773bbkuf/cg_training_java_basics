package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder from its radius and height.
 *
 * @author Shantanu
 * @since 22-12-2026
 */
public class CylinderVolume {

    private static final double PI = 3.14;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the Radius : ");
            double radius = scanner.nextDouble();

            System.out.print("Enter the Height : ");
            double height = scanner.nextDouble();

            double volume = PI * radius * radius * height;
            System.out.printf("The Volume is : %.2f%n", volume);
        }
    }
}
