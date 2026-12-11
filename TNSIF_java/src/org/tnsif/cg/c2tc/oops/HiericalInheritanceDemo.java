package org.tnsif.cg.c2tc.oops;

class BankAccount2//parents class
{
	double balance=20000;
	void deposite(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			System.out.println("amount added successfully");
		}
		
		else
		{
			System.out.println("Invalid amount");
		}
		
	}
	
}
class SavingAccount1 extends BankAccount2//child class
{
	void calculateInterest()
	{
		double interest=balance*5/100;
		System.out.println("interest:" +interest);
		
	}
	}
class CurrentAccount extends BankAccount2//child class
{
	
	void withDraw(double amount) {
		double  overdraftLimit=10000;
		if(amount<=balance+overdraftLimit)
		{
			balance=balance-amount;
			System.out.println("withdraw successful");
			System.out.println("balance:" +balance);
		}
		else
		{
			System.out.println("overdraft Limit exceeded");
		}
	}
	}


public class HiericalInheritanceDemo {

	public static void main(String[] args) {
		SavingAccount1 sa=new SavingAccount1();
		sa.calculateInterest();
		sa.deposite(10000);
		
		CurrentAccount ca=new CurrentAccount();
		
		ca.withDraw(10000);
		

	}

}
