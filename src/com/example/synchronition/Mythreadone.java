package com.example.synchronition;

public class Mythreadone extends Thread {
	Tablecls t;
	public Mythreadone(Tablecls t) {
		this.t = t;
	}
	public void run(int n) {
		t.printtable(2);
	}
	
	

}
