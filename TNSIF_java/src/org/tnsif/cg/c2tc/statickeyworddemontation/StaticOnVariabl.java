package org.tnsif.cg.c2tc.statickeyworddemontation;
//college admission

class Student
{
	static String collegeName="TNSIF";
	static int totalStudent=0;
	String name;
	
	Student(String name)
	{
		this.name=name;
		totalStudent++;
		
	}
	void show()
	{
		System.out.println("name :"+name+" "+"&collegeName:"+collegeName);
	}
	}


public class StaticOnVariabl {

	public static void main(String[] args) {
		Student st=new Student("Ravi");
		Student st2=new Student("meena");
		
		st.show();
		st2.show();
		System.out.println("total student: "+Student.totalStudent);
	}

}
