package com.example.exceptionhandling;
import java.util.Scanner;
public class negsizeexception {
		public static void main(String args[]) {
			Scanner sc = new Scanner(System.in);
			try {
				
				int[] arr = new int[-3];
			}catch(NegativeArraySizeException e) {
				System.out.println(e.getMessage());
			}
			finally {
				System.out.println("final block");
			}
		}

	}
