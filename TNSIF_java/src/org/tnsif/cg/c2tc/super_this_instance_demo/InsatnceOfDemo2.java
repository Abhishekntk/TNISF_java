package org.tnsif.cg.c2tc.super_this_instance_demo;


class PaymentMethod
{
	void makePayment()
	{
		System.out.println("proccessing payment");
	}
}
class CreditCard extends PaymentMethod
{
	void swipeCard()
	{
		System.out.println("swiping card ");
	}
}
class Paypal extends PaymentMethod
{
	void loginToPaypal()
	{
		System.out.println("logging into paypal");
	}
}

public class InsatnceOfDemo2 {

	public static void main(String[] args) {
 
		PaymentMethod pm=new PaymentMethod();
		
		pm=new Paypal();
		if(  pm instanceof CreditCard)
		{
			CreditCard cc=(CreditCard)pm;
			cc.swipeCard();
		}
		else if(pm instanceof Paypal ) {
			Paypal pp=(Paypal)pm;
			pp.loginToPaypal();
		}
		
	}

}
