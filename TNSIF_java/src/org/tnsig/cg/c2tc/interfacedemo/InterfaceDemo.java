package org.tnsig.cg.c2tc.interfacedemo;

public class InterfaceDemo {

	public static void main(String[] args) {
                     Bank bank=new SBI();
                     Bank bank2=new HDFC();
                     
                     bank.deposite(3000);
                     bank.withdraw(2000);
                     System.out.println("SBI interest :"+bank.getInterestRate()+"%");
	
                     bank2.deposite(3000);
                     bank2.withdraw(2000);
                     System.out.println("HDFC interest :"+bank2.getInterestRate()+"%");
	}
	
	
	
	}


