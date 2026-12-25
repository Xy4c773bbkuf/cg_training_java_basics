package com.capgemini.training.controlflow;

public class Factorial {

    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int i = sc.nextInt();
            int fact = 1;
            for(int j=1;j<=i;j++) {
                fact=fact*j;
            }
            System.out.print("Factorial of " + i + " is " + fact);
        }
    }
}
