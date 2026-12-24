package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class AreaOfCircle{
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the Radius : ");
            double Rad = sc.nextDouble();

            final double PI = 3.14;

            double Area = PI * Rad * Rad;

            System.out.printf("The Area of Circle is : %.2f", Area);
        }
    }
}
