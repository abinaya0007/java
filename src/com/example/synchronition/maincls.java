package com.example.synchronition;

public class maincls {
	public static void main(String[] args) {
		Tablecls table = new Tablecls();
		Mythreadone t1 = new Mythreadone(table);
		Mythreadtwo t2 = new Mythreadtwo(table);
		t1.start();
		t2.start();
		
	}

}
