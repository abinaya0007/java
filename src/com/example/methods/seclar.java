package com.example.methods;
import java.util.Scanner;

public class seclar {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int n = sc.nextInt();
			int[] arr = new int[n];
			for(int i=0;i<n;i++) {
				arr[i] = sc.nextInt();
			}
			int large = arr[0];
			int second = arr[0];
			for(int i=1;i<n;i++) {
				if(arr[i] > large) {
					second = large;
					large = arr[i];
				}
				else if(arr[i]>second && arr[i]!= large) {
					second = arr[i];
			}
			System.out.println(second);
		}

	}


}
