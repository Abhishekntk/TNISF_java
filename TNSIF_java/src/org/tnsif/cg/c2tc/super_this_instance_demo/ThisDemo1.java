package org.tnsif.cg.c2tc.super_this_instance_demo;

class Person
{
	private String name;
	 private int age;
	 
	 public void setName(String name) {
			this.name = name;
		}
	public String getName() {
		return name;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getAge() {
		return age;
	}
	void displayDetails() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);
	}
	
}
public class ThisDemo1 {

	public static void main(String[] args) {
		Person p1=new Person();
		p1.setName("abhi");
		p1.setAge(23);
		
			Person p2=new Person();
			p2.setName("abhishek");
			p2.setAge(24);
			
			System.out.println("1st person: ");
			p1.displayDetails();
			System.out.println("2st person: ");
			p2.displayDetails();
			
	}

}
