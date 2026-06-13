package com.example.exceptionhandling;

import java.util.Scanner;


public class throwhandling {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		if(age<18) {
			throw new ArithmeticException("NOT ELIGIBLE");
		}
		System.out.println("eligible");
	}

}
