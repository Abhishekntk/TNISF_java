package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.FileNotFoundException;

public class ThrowsDemo {
	
	void print()
	{
		System.out.println("hello world");
	}
	void fileReading() throws FileNotFoundException
	{
		System.out.println("file not found ");
	}
	void division() throws ArithmeticException , ClassNotFoundException
	{
		System.out.println("can't divide zero");
	}
	
	public static void main(String[] args) {
		ThrowsDemo td=new ThrowsDemo();
		td.print();
		try {
		td.fileReading();
		}catch(Exception e)
		{
			System.out.println(e);
		}
		try {
		td.division();
		}catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		catch(ClassNotFoundException e)
		{
			System.out.println(e);
		}
		
		
	}

}
