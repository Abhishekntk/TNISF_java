package org.tnsif.cg.c2tc.super_this_instance_demo;

class Person5
{
	}

class Employee extends Person5
{
	
}

class Manager extends Employee
{
	

}

public class InstanceOfDemo {

	private static final Employee man = null;

	public static void main(String[] args) {
		Person5 per=new Person5();
		Employee emp=new Employee();
		Manager man=new Manager();
		System.out.println(emp instanceof Employee);
		System.out.println(emp instanceof Person5);
		System.out.println(emp instanceof Manager);
		System.out.println(man instanceof Employee);
		System.out.println(man instanceof Manager);
		System.out.println(man instanceof Person5);
		System.out.println(per instanceof Employee);
		System.out.println(per instanceof Manager);
		System.out.println(per instanceof Person5);

	}

}
