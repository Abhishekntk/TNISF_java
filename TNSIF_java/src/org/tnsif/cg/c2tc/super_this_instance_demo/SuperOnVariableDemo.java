package org.tnsif.cg.c2tc.super_this_instance_demo;

class Patient
{
	double consultationFee=500;
	}
class InsuredPatient extends Patient
{
	double consultationFee=100;
	
	void showfee()
	{
		System.out.println("fee eith insurence :"+consultationFee);
		System.out.println("Normal fee: "+super.consultationFee);
	}
}




public class SuperOnVariableDemo {

	public static void main(String[] args) {
		
		InsuredPatient ip=new InsuredPatient();
		ip.showfee();
	}

}
