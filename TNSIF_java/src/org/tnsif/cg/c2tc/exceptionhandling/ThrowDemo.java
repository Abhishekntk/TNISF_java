package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {
public static void main(String[] args)
{
	int age=18;
	if(age<18)
	{
		throw new ArithmeticException("you are not eligible");
	}
	else 
	{
		System.out.println("you are eligible ");	
	}
}
}
