package com.example.InterfaceExample;

public class Sphere implements Shape1,Shape2 {
	double radius = 3.6;
	
	public void area() {
		double res = 4*pi*radius*radius;
		System.out.println("area of sphere= "+res);
		
		
	}
	public void volume() {
		double res = ((4/3)*pi*radius*radius*radius);
		System.out.println("volume of sphere= "+res);
		
		
	}
	

	
}
