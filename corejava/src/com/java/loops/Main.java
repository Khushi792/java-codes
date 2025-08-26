package com.java.loops;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
	
	/*
	int result=0;
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the number to check:");
	int number = sc.nextInt();
	int i;
	for(i=1;i<=number/2;i++) {
		if(number%i!=0){
			result=1;
		}
		else {
			result=0;
		}
	
	}
	if(result==1){
		System.out.println("number is prime");
		
	}
	else {
		System.out.println("number is not prime");
	}
	
	*/
	/*
	int i=1;
	int j=1;
	System.out.println("enter the value of n");
	Scanner sc= new Scanner(System.in);
	int n= sc.nextInt();
	while( i<=n) {
		System.out.println(i);
		i++;
	}
	do {
		System.out.println(j);
		j++;
	}while( j<=10);
	
	for( i=1;i<=10;i++) {
		System.out.println("10"+"*"+i+"= "+i*10);
	}
	
	*/
	/*
	//ARRAY without initialization 
	int arr[]=new int[5];
	arr[0]=1;
	arr[1]=2;
	System.out.println("arr[1] = "+arr[1]);
	
	//ARRAY with initialization
	int brr[]= {1,2,3,4,5};
	System.out.println("brr[2] = "+brr[2]);
	
	//PRINT ARRAY USING FOR LOOP
	for(int i=0;i<=4;i++) {
		System.out.print(brr[i]+"  ");
	}

	//LENGTH OF ARR
	System.out.println();
	System.out.println("length of arr = "+arr.length);
	
	//PRINT ARRAY USING FOR LOOP AND ARR.LENGTH
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
		
	}
	System.out.println();
	//ENHANCED FOR Loop
	for(int i:arr) {
		System.out.print(i+" ");
	}
	*/
	
	
	//inputing elements of array and printing them
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int[]array=new int[size];
		System.out.println("enter the elements of array");
		for(int i=0;i<size;i++) {
			array[i]=sc.nextInt();
		}
		System.out.println(" the elements of array are ");
		for(int x=0;x<size;x++) {
			System.out.println(array[x]);
		}
	}
}




