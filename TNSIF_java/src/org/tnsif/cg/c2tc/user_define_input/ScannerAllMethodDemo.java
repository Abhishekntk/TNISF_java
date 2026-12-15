package org.tnsif.cg.c2tc.user_define_input;
import java.util.Scanner;
public class ScannerAllMethodDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name");
		 String name=sc.nextLine();
		 
		 System.out.println("enter your age ");
		 int age=sc.nextInt();
		 
		 System.out.println("enter your height");
		 float hieght=sc.nextFloat();
		 
		 System.out.println("are your student ");
		 boolean isstudent=sc.nextBoolean();
		 
		 System.out.println("enter your aadhar number");
		 long aadhar=sc.nextLong();
		 
		 sc.nextLine();
		 
		 System.out.println("fav tv teacher");
		 String teacher=sc.nextLine();
		 
		 System.out.println("enter your hobby");
		 String hobby= sc.nextLine();
		
		 System.out.println("enter your daily reading time");
		 byte time=sc.nextByte();
		
		 System.out.println("enter your cgpa");
		 double cgpa=sc.nextDouble();
		 
		 System.out.println("enter yourno of sibling");
		 short sibling=sc.nextShort();
		 
		 System.out.println("student info");
		 
		 System.out.println("name :"+name);
		 System.out.println("age :"+age);
		 System.out.println("height :"+hieght);
		 System.out.println("isstudent: "+isstudent);
		 System.out.println("fav teacher: "+teacher);
		 System.out.println("hobby: "+hobby);
		 System.out.println("reading time: "+time);
		 System.out.println("cgpa is : "+ cgpa);
		 System.out.println("siblings :"+sibling);
		
		 
		 sc.close();
		
	}

}
