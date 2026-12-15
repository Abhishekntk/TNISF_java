package org.tnsif.cg.c2tc.user_define_input;
import java.util.*;
public class AdvanceScannerMethod {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("eneter the amount to deposit");
		double balance=10000;
		System.out.println("Balance: "+balance);
		
		while(sc.hasNext())
		{
			if(sc.hasNextInt())
			{
				int amount=sc.nextInt();
				balance=balance+amount;
				System.out.println("Deposite: "+amount+" "+" balance :"+balance);
			}
			else if(sc.hasNextDouble())
			{
				int amount=sc.nextInt();
				balance=balance+amount;
				System.out.println("Deposite: "+amount+" "+" balance :"+balance);
			}
			else 
			{
				String text=sc.next();
				if(text.equals("exit"))
				{
					break;
				}
				System.out.println();
				
			}
		}
		

	}

}
