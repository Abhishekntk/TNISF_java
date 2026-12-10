package org.tnsif.cg.c2tc.javabasic;

public class VariableDemo {

	int price=490;// instant var
	void print()
	{
	
		String msg="Thank you for shopping";// local var
		System.out.println(msg);
		
	}
	
	static String message="Welcome to capgamini coding centr";
	
	
	public static void main(String[] args) {
		VariableDemo obj=new VariableDemo();
		System.out.println(obj.price);//instant var
		System.out.println(VariableDemo.message);// static var
		obj.print();
		

	}

}

