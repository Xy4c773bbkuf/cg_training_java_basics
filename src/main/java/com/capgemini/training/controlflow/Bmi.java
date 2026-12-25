package com.capgemini.training.controlflow;

public class Bmi {

    public static void main(String[] args) {
        System.out.println("Enter the weight in kg");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            double weight = sc.nextDouble();
            System.out.println("Enter the height in meters");
            double height = sc.nextDouble();
            double bmi = weight/(height*height);
            System.out.println("BMI is " + bmi);
            if(bmi<18.5) {
                System.out.println("You are underweight");
            }
            else if(bmi>=18.5 && bmi<=24.9) {
                System.out.println("You are normal weight");
            }
            else if(bmi>=25 && bmi<=29.9) {
                System.out.println("You are overweight");
            }
            else {
                System.out.println("You are obese");
            }
        }
    }
}
