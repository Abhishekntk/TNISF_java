package org.tnsif.cg.c2tc.oops;

class Employee5
{
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	 Employee5()
	{
		
	}
	 Employee5(int employeeId,String employeeName)
	 {
		 this.employeeId=employeeId;
		 this.employeeName=employeeName;
	 }
	 Employee5(int employeeId,String employeeName,String department)
	 {
		 this.employeeId=employeeId;
		 this.employeeName=employeeName;
		 this.department=department;
	 }
	 Employee5(int employeeId,String employeeName,String department,double salary)
	 {
		 this.employeeId=employeeId;
		 this.employeeName=employeeName;
		 this.department=department;
		 this.salary=salary;
	 }
	void displayDetails() {
		
		System.out.println("employeeID: "+employeeId);
		System.out.println("employeeName: "+employeeName);
		System.out.println("employeedepartment: "+department);
		System.out.println("employeeSalary: "+salary);
		System.out.println("-----------------");
	}
}

public class ConstructorOverloadingDemo {

	public static void main(String[] args) {
		Employee5 emp1=new Employee5();
	    Employee5 emp2=new Employee5(101,"hari","sales");
		Employee5 emp3=new Employee5(101,"harina");
		Employee5 emp4=new Employee5(101,"hariharan","sales", 14000);
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();
		
		

	}

}
