package com.capgemini.training.controlflow;

public class WhileCountdown {

    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int i = sc.nextInt();
            while(i>=0) {
                System.out.println(i);
                i--;
            }
        }
    }
}
