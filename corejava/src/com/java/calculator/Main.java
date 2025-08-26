package com.java.calculator;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the operation you want to perform :" );
		System.out.println("1. Addition");
		System.out.println("2. subtraction");
		System.out.println("3. multiplication");
		System.out.println("4. division");
		
		Scanner sc = new Scanner(System.in);
		int userinput = sc.nextInt();
		int num1;
		int num2;
		int result;
		
		System.out.println("you wanted to perform operation :" + userinput);
		switch (userinput) {
		case 1:
			System.out.println("enter the first number");
			num1 = sc.nextInt();
			System.out.println("enter the second number");
			num2 = sc.nextInt();
			result = num1 + num2;
			System.out.println("your result is " + result);
			break;

		case 2:
			System.out.println("enter the first number");
			num1 = sc.nextInt();
			System.out.println("enter the second number");
			num2 = sc.nextInt();
			result = num1 - num2;
			System.out.println("your result is " + result);
			break;

		case 3:
			System.out.println("enter the first number");
			num1 = sc.nextInt();
			System.out.println("enter the second number");
			num2 = sc.nextInt();
			result = num1 * num2;
			System.out.println("your result is " + result);
			break;

		case 4:
			System.out.println("enter the first number");
			num1 = sc.nextInt();
			System.out.println("enter the second number");
			num2 = sc.nextInt();
			if (num2 != 0) {
				result = num1 / num2;
				System.out.println("your result is " + result);
			} else {
				System.out.println("you cannot divide a number with 0 ");
			}

			break;

		default: {
			System.err.println("enter a valid operation");
			break;
		}

		}

	}

}
