package org.tnsif.cg.c2tc.oops;

abstract class ATM{
	void welcomeMessage()
	{
		System.out.println("Welcome to the ATM");
	}
	 abstract void insertCard();
	 abstract void enterPin();
	 abstract void withdraw();
	 abstract void checkBalance();
}
class SBI extends ATM{

	@Override
	void insertCard() {
		System.out.println("inser the card");
		
	}

	@Override
	void enterPin() {
		System.out.println("enter the pin");
		
	}

	@Override
	void withdraw() {
		System.out.println("enter the amount to withdraw");
		
	}

	@Override
	void checkBalance() {
		System.out.println("show the balence");
		
	}
	
}
public class AbstractionDemo {
	
public  static void main(String[] args) {
	 ATM sbi=new SBI();//class is main class but constructo is a that which extend 
	 sbi.welcomeMessage();
	 sbi.enterPin();
	 sbi.insertCard();
	 sbi.checkBalance();
	 sbi.withdraw();
	 
}
}
