package org.tnsif.cg.c2tc.super_this_instance_demo;



class Patient2//pc
{
	String patientId;
	String name;
	
	Patient2(String patientID,String name )
	{
		this.patientId=patientID;
		this.name=name;
		System.out.println("parents constructor: "+name);
	}
	}

class InsuredPatient2 extends Patient2//cc
{
	String insurenceCompany;
	
	InsuredPatient2(String patientID, String name,String insurenceCompany) {
		super(patientID, name);
		this.insurenceCompany=insurenceCompany;
		System.out.println("child constructor: insurence linked to "+insurenceCompany);
		
		
	}
	
		void showDetails()
		{
			System.out.println("patientID: "+patientId);
			System.out.println("name: "+name);
			System.out.println("insurence:"+insurenceCompany);
		}
		
	}
	
	
public class SuperOnConstructorDemo {

	public static void main(String[] args) {
		InsuredPatient2 Ip2=new InsuredPatient2("p202","suresh","starhealth");
		Ip2.showDetails();

	}

}
