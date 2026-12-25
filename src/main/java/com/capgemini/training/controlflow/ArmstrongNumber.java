package com.capgemini.training.controlflow;

public class ArmstrongNumber {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int num = sc.nextInt();
            int originalNum = num;
            int sum = 0;
            int digits = String.valueOf(num).length();

            while (num > 0) {
                int digit = num % 10;
                sum += Math.pow(digit, digits);
                num /= 10;
            }

            if (sum == originalNum) {
                System.out.println(originalNum + " is an Armstrong number.");
            } else {
                System.out.println(originalNum + " is not an Armstrong number.");
            }
        }
    }
}
