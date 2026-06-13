package com.example.exceptionhandling;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.*;
public class Ioexceptin {
	public static void main(String args[]) {
		try {
			FileReader f= new FileReader("path");
					System.out.println("file opened");
			
		}
		catch(FileNotFoundException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("final block");
		}
	
		}
	}


