package org.tnsif.cg.c2tc.finalkeyworddemonstration;

  class Bank1
{
	final void showBankRules()
	{
		System.out.println("Rules :minimum balance rs.1000");
	}
	void interest()
	{
		System.out.println("Bank interest is 4%");
	
	}
}

class SavingAccount extends Bank1
{
	void interest()
	{
		System.out.println("Bank interest for saving account is 6%");
	}
	
}
public class FInalOnMethod {

	public static void main(String[] args) {
		SavingAccount sa=new SavingAccount();
		Bank1 sb=new Bank1();
		sb.interest();
		
		sa.showBankRules();
		sa.interest();
	}

}
