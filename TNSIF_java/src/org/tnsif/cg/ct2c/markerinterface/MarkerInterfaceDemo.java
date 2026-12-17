package org.tnsif.cg.ct2c.markerinterface;

public class MarkerInterfaceDemo {

	public static void main(String[] args) {
		Registration s1=new Student(101,"neha",12000,"python");
		Registration s2=new Student(102,"hema",30000,"java");
		
		Object obj=new Object();
		
		if(s1 instanceof Registration)
		{
			System.out.println("student is Registred");
		}
		else 
		{
			System.out.println("student is not  Registred");
		}
		
	}

}
