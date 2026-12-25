package com.capgemini.training.controlflow;

public class DigitsInAnInteger {

    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int i = sc.nextInt();
            int count=0;
            while(i!=0) {
                i=i/10;
                count++;
            }
            System.out.print("Number of digits in the given integer is " + count);
        }
    }
}
