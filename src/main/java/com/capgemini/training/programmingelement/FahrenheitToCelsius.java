package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class FahrenheitToCelsius{
	public static void main (String[] args){
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("Enter temperature in Fahrenheit : ");
			double far = scanner.nextDouble();
			
			double cel = (far - 32) * 5 / 9;
			
			System.out.printf("The temperature in Celsius is : %.2f" , cel);
		}
		}
}
