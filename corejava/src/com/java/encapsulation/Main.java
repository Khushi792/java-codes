package com.java.encapsulation;

public class Main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicles car=new Vehicles();
		car.setColor("red");
		String color=car.getColor();
		System.out.println( "color of the car is :"+ color);
		car.setWheels(4);
		int wheels=car.getWheels();
		System.out.println("no of wheels in car : "+wheels);
		

	}

}
