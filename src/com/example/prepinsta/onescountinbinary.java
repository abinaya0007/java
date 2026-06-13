package com.example.prepinsta;
import java.util.*;
public class onescountinbinary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] res = new int[n+1];
			
		for(int i =0;i<=n;i++) {
			String binaryn = Integer.toBinaryString(i);
			int count=0;
			for(int j =0;j<binaryn.length();j++) {
				if(binaryn.charAt(j)=='1') {
					count++;
				}
				res[i] = count;
				
				
			}
			
		}
		for(int i =0;i<res.length;i++)
			System.out.print(res[i]+" ");
		
	}

}
