package com.example.exceptionhandling;
import java.util.*;
public class indexoutofbound {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int[] arr = {10,2,60,68,};
		
		try {
			
			System.out.println(arr[5]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("final block");
		}
	}

}
