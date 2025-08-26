package com.java.Stringmethods;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the textword :");
		String p=sc.nextLine();
		
	 StringBuffer word=new StringBuffer(p);
	 System.out.println("the word you enter is :"+ word);
	 int result=1;
	int x=word.length()-1;
	 for(int i=0;i<x;i++) {
		 if(word.charAt(i)!=word.charAt(x-i)){
			result=0;
		 }
	 }
	 if(result==1) {
		 System.out.println("word is palindrome");
	 }
	 else {
		 System.out.println("word is not palindrome");
	 }
	 
	 

	}

}
