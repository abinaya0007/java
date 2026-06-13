package com.example.exceptionhandling;

public class BankAccount {
	double balance =5000;
	void withdraw(double amount) throws InsufficientBalanceException{
		if(balance<amount) {
			throw new InsufficientBalanceException("less amount");
		}
	balance -= amount;
	System.out.println("successful");
	}
}


