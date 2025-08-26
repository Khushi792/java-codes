package com.java.oops;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("ACTIVA");
		Vehicle activa =new Vehicle();
		activa.wheels=2;
		activa. milege="50km";
		activa.gear="no";
		activa. fueltype="petrol";
		activa. brand="honda";
		activa.price=120000;
		activa. color="brown";
		activa. type= "two wheeler";
		
		System.out.println( "wheels = "+  activa.wheels);
		System.out.println("brand = "+activa.brand);
		
		System.out.println("behaviours.............");
		activa.transport();
		activa.braking();
		activa.acceralation();
		
		System.out.println();
		
		System.out.println("ALTO");
		Vehicle alto =new Vehicle();
		alto.wheels=4;
		alto. milege="20 km";
		alto.gear="yes 5 gear";
		alto. fueltype="petrol";
		alto. brand="maruti";
		alto.price=700000;
		alto. color="grey";
		alto. type="four wheeler";
		
		System.out.println( "wheels = "+alto.wheels);
		System.out.println( "Brand = "+alto.brand);
		System.out.println( "color = "+alto.color);
		System.out.println("behaviours.............");
		alto.transport();
		alto.braking();
		alto.acceralation();
		alto.cargo();
		
		
	}

}
