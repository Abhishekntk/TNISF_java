package org.tnsif.cg.c2tc.oops;

class Bank3
{
	void getLoanInterestRate()
	{
		System.out.println("General bank interest rate");
	}
	}
class SBI1 extends Bank3
{
	 void getLoanInterestRate()
	{
		System.out.println("sbi interest rate is: 7%");
	}
	
	}
class HDFC extends Bank3
{
	 void getLoanInterestRate()
	{
		System.out.println("HDFC interest rate is: 8%");
	}
	
	}

public class MethodOverRidingDemo {

	public static void main(String[] args) {
		SBI1 s=new SBI1();
		s.getLoanInterestRate();
		
		HDFC h=new HDFC();
		h.getLoanInterestRate();

	}

}
