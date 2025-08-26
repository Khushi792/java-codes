package com.java.operators;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		// conditions........
		/*
		 * int age = 18;
		 * 
		 * boolean adhar = false; boolean pass = false; boolean voterid = false; boolean
		 * pancard = true; String nationality = "indian"; if (age >= 18 && nationality
		 * == "indian") {
		 * 
		 * if (adhar || pass || voterid || !pancard) {
		 * System.out.println("eligible to vote"); // if any one document is present }
		 * else { // if no document is present
		 * System.out.println("not a valid proof for eligibility"); }
		 * 
		 * } else { System.out.println("you are not eligible to vote"); }
		 */
		
		//if else if example-------------
		/*
		float time = 1.59f;
		if (time >= 6.00 && time < 12.00) {
			System.out.println("good morning");
		} 
		else if (time >= 12.00 && time < 16.00) {
			System.out.println("good afternoon");
		} 
		else if (time >= 16.00 && time < 20.00) {
			System.out.println("good evening");
		} 
		else if (time >= 20.00 && time < 24.00) {
			System.out.println("good night");
		} 
		else if (time >= 00.00 && time < 6.00) {
			System.out.println("good mid night");
		} 

		else {
			System.out.println("NOT A VALID TIME UNIT");
		}
		*/
		
		/*
		 * EVEN OR ODD NUMBER CHECK
	
		System.out.println("enter the number :");
		Scanner sc =new Scanner(System.in);
		 int number=sc.nextInt();
		if(number%2==0) {
			System.out.println (number +" is even");
		}
		else {System.out.println(number +" is odd");}
		
	 */
		
		System.out.println("enter a number : ");
		Scanner sc= new Scanner (System.in);
		int number =sc.nextInt();
		if(number<0) {
			System.out.println("number is negative");
		}
		else {
		System.out.println("number is positive");
		}
	
	 
	}
}




