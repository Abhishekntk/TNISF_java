package org.tnsif.cg.c2tc.exceptionhandling;

public class MultipleCatchBlockDemo {

	public static void main(String[] args) {
		int n[]=new int[4];//4 element(0,1,2,3)
		try {
		n[9]=50/0;
		System.out.println(n[9]);
		}catch(ArithmeticException e)
		{
			System.out.println("ArithmeticException"+e.getMessage());
			
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("ArrayIndexOutOfBondsException"+e.getMessage());
		}
		
	}

	private static String getMessage() {
		// TODO Auto-generated method stub
		return null;
	}

	
	}


