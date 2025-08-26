package com.java.polymorphism;

public class Main {
	public static void main(String[] args) {
		Calculater c=new Calculater();
		System.out.println(c.add(10, 20));
		System.out.println(c.add(10, 20,30));//method overloading
	}
	
}
