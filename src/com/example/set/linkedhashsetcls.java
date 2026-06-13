package com.example.set;
import java.util.LinkedHashSet;
public class linkedhashsetcls {
		public static void main(String[] args) {
		LinkedHashSet<Integer> s = new LinkedHashSet<Integer>();
		s.add(1);
		s.add(2);
		s.add(2);
		s.add(null);
		s.add(null);
		System.out.println(s);

	}

}
