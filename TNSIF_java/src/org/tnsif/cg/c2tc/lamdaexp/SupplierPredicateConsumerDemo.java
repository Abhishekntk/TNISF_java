package org.tnsif.cg.c2tc.lamdaexp;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierPredicateConsumerDemo {

	public static void main(String[] args) {
	      //Supplier :generate id 
		   Supplier<String> bookingId=()->"movie12345";
		
         //Predicate: checks age
		  Predicate<Integer> checkAge=age->age>=18;
		
		 //Consumer display confirmation
		  Consumer<String> confirmation=id->System.out.println("booking confirm: "+bookingId.get());
		
		int age=20;
		System.out.println("booking id: "+bookingId.get());
		
		if(checkAge.test(age))
		{
			confirmation.accept(bookingId.get());
			
		}
		else 
		{
			System.out.println("booking not allowed ");
		}
		
	}

}
