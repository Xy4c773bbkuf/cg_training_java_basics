package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class CylinderVolume{
	public static void main (String[] args){
		try (Scanner scanner = new Scanner(System.in)) {
			final double PI = 3.14;
			
			System.out.print("Enter the Radius : ");
			double Rad = scanner.nextDouble();
			
			System.out.print("Enter the Height : ");
			double Height = scanner.nextDouble();
			
			double Vol = PI * Rad * Rad * Height;
			
			System.out.printf("The Volume is : %.2f", Vol);
		}
		
	}
}
