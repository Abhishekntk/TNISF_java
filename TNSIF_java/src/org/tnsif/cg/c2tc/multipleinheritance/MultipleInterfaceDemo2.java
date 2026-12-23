package org.tnsif.cg.c2tc.multipleinheritance;

interface BankAccount7
{
	default void transactionDetails()
	{
		System.out.println("Bank Account Details");
	}
}
interface UPIPayment7
{
	default void transactionDetails()
	{
		System.out.println("UPI Payment Details");
	}
}
class PhonePe implements BankAccount7,UPIPayment7
{

	@Override
	public void transactionDetails() {
		System.out.println("PhonePee Transaction Details");
		
		BankAccount7.super.transactionDetails();
		UPIPayment7.super.transactionDetails();
	}
	
}

public class MultipleInterfaceDemo2 {

	public static void main(String[] args) {
		

		PhonePe pee=new PhonePe();
		pee.transactionDetails();


	}

}
