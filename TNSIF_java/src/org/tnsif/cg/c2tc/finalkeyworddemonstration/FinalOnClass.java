package org.tnsif.cg.c2tc.finalkeyworddemonstration;

 final class aadharCard
{
	long aadharNumber=23456789L;
	String name="Ravi Kumer";
	String dob="15-08-2023";


void display()
{
	System.out.println("aadhar: "+aadharNumber);
	System.out.println("name: "+name);
	System.out.println("dob: "+dob);
}
}
/*class NewAadhar extends aadharCard
{
	}*/

public class FinalOnClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		aadharCard aa=new aadharCard();
		aa.display();
				
	}

}
