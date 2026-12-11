package org.tnsif.cg.c2tc.oops;


class BankAccount1//super class
{
  double balance=50000;
  
  void checkBalance()
  {
	  System.out.println("Balance:"+balance);
  }
}
class LoanAmount extends BankAccount1
{
	double calculateInterest(double loanAmount, double rate)
	{
		return loanAmount*rate/100;
	}
	
	}

class HomeLoamAmount extends LoanAmount
{
	void calculateTotal(double loanAmount,double interest)
			{
		double total=loanAmount+interest;
		
		System.out.println("LoanAmount :"+loanAmount);
		 System.out.println("Interest :"+interest);
		 System.out.println("total amount :"+total);
			}

	    
	
}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		HomeLoamAmount hla=new HomeLoamAmount();
		hla.checkBalance();
		 double interest =hla.calculateInterest(100000, 4);
		hla.calculateTotal(100000,interest );
				
  
	}

}
