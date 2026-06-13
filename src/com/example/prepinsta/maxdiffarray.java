package com.example.prepinsta;
import java.util.*;
public class maxdiffarray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) {
			nums[i] = sc.nextInt();
		}
		Arrays.sort(nums);
		int val = 0;
		for(int i=0;i<n-1;i++) {
			int res = nums[i+1] - nums[i];
			if(res>val) {
				val = res;
			}
		}
		System.out.println(val);
	
		
	}

}
