package com.java.polymorphism;
//method overloading - same function diff parameters (can be no of parameters or diff datatypes)
/*method overriding - parent and child class have same function with diff implementation
if we are creating object of child class the child class imp 
should occur we have to use @override in child class if we using same function name*/
public class Calculater {
	public int add(int a,int b) {
		return a+b;
	}
	public int add(int a,int b,int c) {
		return a+b+c;
	}


}
