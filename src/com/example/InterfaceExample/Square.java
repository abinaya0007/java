package com.example.InterfaceExample;

public class Square implements Shape1 {
	double radius = 4.2;
	
	public void area() {
		double res = radius*radius;
		System.out.println("area of square= "+res );
	}

	

}
