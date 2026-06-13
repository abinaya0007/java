package com.example.synchronition;


public class Mythreadtwo extends Thread {
	Tablecls t;
	public Mythreadtwo(Tablecls t) {
		this.t = t;
	}
	public void run(int n) {
		t.printtable(4);
		}
		
		

	}



