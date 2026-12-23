package org.tnsif.cg.c2tc.lamdaexp;

interface Salary1
{
	double claculate(double salary,double bonusPercentage);
}

public class LambdaWithTwoPara {

	public static void main(String[] args) {
		Salary1 sal=(salary,bonus)-> 
			
			salary+(salary*bonus/100);
			double res=sal.claculate(40000, 10);
			System.out.println("total sal after bonus :"+res);
		
	}

}
