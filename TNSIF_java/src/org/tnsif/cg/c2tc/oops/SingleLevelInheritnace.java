package org.tnsif.cg.c2tc.oops;
//parent class
	class BankAccount{
		double balance=10000;
		
		void deposite(double amount) {
			if(amount>0) {
				balance=balance+amount;
				System.out.println("amount deposite :"+amount);
				System.out.println("Balence: "+balance);
			}
			else
			{
				System.out.println("Invalide deposite amount");
			}
		}
		void withdraw(double amount)
		{
			if(amount>0&& amount<= balance)
			{
			    balance=balance-amount;
			    System.out.println("amont withdraw: "+amount);
			    System.out.println("after withdraw: "+balance);
			}
			
		}
	}
	//child class
	class SavingAccount extends BankAccount
	{
		void CalculateIntrest() {
			double rate=5.0;
			double Interest=balance*rate/100;
			
			balance=balance+Interest;
			System.out.println("intrest: "+Interest);
			System.out.println("total balance: "+balance);
		}
	}

public class SingleLevelInheritnace {
	
	public static void main(String[] args) {
		
//create a object of child class
		SavingAccount sa=new SavingAccount();
		sa.deposite(200);
		sa.withdraw(20);
		sa.CalculateIntrest();
	}
	

}
