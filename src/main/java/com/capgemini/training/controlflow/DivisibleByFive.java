package com.capgemini.training.controlflow;

public class DivisibleByFive {
    
    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
        int i = sc.nextInt();
            if(i%5==0) {
                System.out.print(i + " is divisible by 5");
            }
        }
    }
}
