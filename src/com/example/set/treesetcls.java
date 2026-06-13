package com.example.set;
import java.util.TreeSet;
public class treesetcls {
	public static void main(String[] args) {
	TreeSet<Integer> s = new TreeSet<Integer>();
	s.add(1);
	s.add(2);
	s.add(2);
	//s.add(null);no null is allowed
	//s.add(null);
	System.out.println(s);

}
}
