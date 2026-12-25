package com.capgemini.training.controlflow;

public class PrimeNumber {

    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int i = sc.nextInt();
            boolean isPrime = true;
            if(i<=1) {
                isPrime = false;
            }
            else {
                for(int j=2;j<=Math.sqrt(i);j++) {
                    if(i%j==0) {
                        isPrime = false;
                        break;
                    }
                }
            }
            if(isPrime) {
                System.out.print(i + " is a prime number");
            }
            else {
                System.out.print(i + " is not a prime number");
            }
        }
    }
}
