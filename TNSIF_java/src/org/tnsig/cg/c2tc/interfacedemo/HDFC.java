package org.tnsig.cg.c2tc.interfacedemo;

public class HDFC implements Bank {

    double balance=2000;
	@Override
	public void deposite(double amount) {
          balance=balance+amount;
          System.out.println("HDFC : deposite "+amount+"balance :"+balance);
	}

	@Override
	public void withdraw(double amount) {
		balance=balance-amount;
		System.out.println("HDFC  withdraw "+amount+"balance :"+balance);
		
		
	}

	@Override
	public double getInterestRate() {
		
		return 3.5;
	}

}
