package com.capgemini.training.controlflow;

public class CalculatorUsingSwitchCase {

    public static void main(String[] args) {
        System.out.println("Enter the first number");
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            int a = sc.nextInt();
            System.out.println("Enter the second number");
            int b = sc.nextInt();
            System.out.println("Enter the operation (+, -, *, /)");
            char op = sc.next().charAt(0);
            switch(op) {
                case '+':
                    System.out.println("Result: " + (a + b));
                    break;
                case '-':
                    System.out.println("Result: " + (a - b));
                    break;
                case '*':
                    System.out.println("Result: " + (a * b));
                    break;
                case '/':
                    if(b != 0) {
                        System.out.println("Result: " + (a / b));
                    } else {
                        System.out.println("Cannot divide by zero");
                    }
                    break;
                default:
                    System.out.println("Invalid operation");
            }
        }
    }
}
