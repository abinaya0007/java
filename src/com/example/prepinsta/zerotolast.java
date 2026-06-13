package com.example.prepinsta;
import java.util.*;
public class zerotolast {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i =0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int[] res = new int[n];
		int k=0;
		for(int i=0;i<n;i++) {
			if(arr[i]!=0) {
				res[k] = arr[i];
				k++;
			}
			
		}
		System.out.println(Arrays.toString(res));
		
		
	}

}
