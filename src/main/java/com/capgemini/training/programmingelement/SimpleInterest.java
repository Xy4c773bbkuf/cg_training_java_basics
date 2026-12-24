package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class SimpleInterest{
	public static void main(String[] args){
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Enter the Principal : ");
			int Principal = sc.nextInt();
			
			System.out.print("Enter the time in years : ");
			int Time = sc.nextInt();
			
			System.out.print("Enter the rate of interest : ");
			float roi = sc.nextFloat();
			
			float Si = (float)Principal * (float)Time * roi;
			
			System.out.printf("The final interest amount is : %.2f", Si);
		}
	}
}
