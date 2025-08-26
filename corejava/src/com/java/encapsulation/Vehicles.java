package com.java.encapsulation;
 
/* .. encapsulation is the process of keeping the variables private 
      and accessing them through getters and setters which are public function
   .. we encapsulated all details in one file and keeping the variables private..
   
 */

public class Vehicles {
	private int wheels;
	private String color;
	public int getWheels() {
		return wheels;
	}
	public void setWheels(int wheels) {
		this.wheels = wheels;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}

}
