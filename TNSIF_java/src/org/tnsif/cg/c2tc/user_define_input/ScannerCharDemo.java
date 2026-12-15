package org.tnsif.cg.c2tc.user_define_input;
import java.util.Scanner; 

public class ScannerCharDemo {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		char  ch=sc.next().charAt(4);
		System.out.println(" 5th char of the string: "+ch);
		sc.close();
				

	}

}
