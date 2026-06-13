package com.example.exceptionhandling;

public class mainme {
	public static void main(System args[]) throws InsufficientBalanceException {
		BankAccount acc =  new BankAccount() ;
		acc.withdraw(7000);
		acc.withdraw(5000);
	}

}
