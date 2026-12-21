package org.tnsif.cg.c2tc.exceptionhandling;

public class StringIndexOutOfBondsExceptionDemo {

	public static void main(String[] args) {
		String str="hello";
			try {	
		char ch=str.charAt(5);
		System.out.println(ch);
			}catch(Exception e)
			{
				System.out.println(e);
			}
	}

}
