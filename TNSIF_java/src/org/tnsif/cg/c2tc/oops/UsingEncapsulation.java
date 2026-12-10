package org.tnsif.cg.c2tc.oops;

class Employee1
{
	private String name;
	private int employeeId;
    private double salary;
    
    public void setName(String name) {
		this.name = name;
	}
    public String getName() {
		return name;
	}
	
    public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getSalary() {
		return salary;
	}	
}
public class UsingEncapsulation {

	public static void main(String[] args) {
		Employee1 emp=new Employee1();
		emp.setName("pawan");
		emp.setEmployeeId(139);
		emp.setSalary(60000);
		
		System.out.println("employee id: "+emp.getEmployeeId());
		System.out.println("employee name: "+emp.getName());
		System.out.println("employee: "+emp.getSalary());
	}

}
