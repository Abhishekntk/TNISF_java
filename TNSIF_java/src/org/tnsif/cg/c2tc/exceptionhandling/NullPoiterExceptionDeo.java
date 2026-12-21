package org.tnsif.cg.c2tc.exceptionhandling;

public class NullPoiterExceptionDeo {

	public static void main(String[] args) {
            try {
		     String str=null;
             System.out.println(str.length());
            }catch(Exception e)
            {
            	 System.out.println(e);
            }
            System.out.println("hellom1,2,3 micu  testing ");
	}

}
