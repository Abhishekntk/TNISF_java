package org.tnsif.cg.c2tc.lamdaexp;

interface Bonus1
{
	double calculate(double salary);
}

public class LambdaWithOnePara {

	public static void main(String[] args) {
		
		// Bonus1 bonus=(salary)->{salary*10\100; lambda exp
	    Bonus1 bonus=salary->salary*10\100;// sama its also lambda exp
	    
	    double result=bonus.calculate(40000);
	    
	  System.out.println("bonus: "+result);

	}

}
