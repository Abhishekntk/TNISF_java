package org.tnsif.cg.c2tc.super_this_instance_demo;



class Patient1// p class 
 {
    String paatientId="p201";
      String name ="suresh";
      
      
      void showBill()
      {
    	  System.out.println("patient ID:" +paatientId);
    	  System.out.println("Name "+name);
    	 
      }

}

class InsuredPatient1 extends Patient1

{
	int bill;
	String insurenceCompany="StarHealth";

	
void showBill()
{
	super.showBill();
	System.out.println("InsurenceComapnyName: "+insurenceCompany);
}
void bill(int bill) {
	System.out.println("the bill is: "+bill);
}
}
public class SuperOnMethodDEmo {

	public static void main(String[] args) {
          
		InsuredPatient1 IP=new InsuredPatient1();
		IP.showBill();
		IP.bill(2000);
	
		

	}

}
