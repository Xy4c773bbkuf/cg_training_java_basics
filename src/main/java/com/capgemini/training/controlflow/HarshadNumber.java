package com.capgemini.training.controlflow;

public class HarshadNumber {

    public static void main(String[] args) {
        System.out.println("Enter the number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int i = sc.nextInt();
            int sum = 0;
            int temp = i;
            while(temp>0) {
                sum += temp%10;
                temp /= 10;
            }
            if(i%sum==0) {
                System.out.print(i + " is a Harshad number");
            }
            else {
                System.out.print(i + " is not a Harshad number");
            }
        }
    }
}
