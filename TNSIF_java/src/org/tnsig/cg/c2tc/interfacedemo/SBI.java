package org.tnsig.cg.c2tc.interfacedemo;


public class SBI implements Bank
{
            double balance=5000;
	@Override
	public void deposite(double amount) {
             balance=balance+amount;
             System.out.println("SBI : deposite "+amount+"balance :"+balance);
	}

	@Override
	public void withdraw(double amount) {
		balance=balance-amount;
		System.out.println("SBI : withdraw "+amount+"balance :"+balance);
		
		
	}

	@Override
	public double getInterestRate() {
		
		return 4.0;
	}

}
