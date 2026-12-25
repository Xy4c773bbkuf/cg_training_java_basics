package com.capgemini.training.controlflow;

public class CanVote {

    public static void main(String[] args) {
        System.out.println("Enter the age");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int i = sc.nextInt();
            if(i>=18) {
                System.out.print("You can vote");
            }
            else {
                System.out.print("You cannot vote");
            }
        }
    }
}
