package org.tnsif.cg.c2tc.javabasic;

public class TypeCastingDemo {

	public static void main(String[] args) {
		//implicit casting 
		//shopping cart
		
		int quantity=3;
		double pricePerItem=99.50;
		double totalPrice=quantity*pricePerItem;//here int-(converting)->double automatic

		
		//Explicite casting
		
		 double discount=10.75;
		 int roundedDiscount=(int)discount;//explicite(narrowing)
		 
		 double finalAmount=totalPrice-roundedDiscount;
		 
		 System.out.println("Online shopping summery");
		 System.out.println("Items Bought"+quantity);
		 System.out.println("price per item:"+pricePerItem);
		 System.out.println("Total price:"+totalPrice);
		 System.out.println("Discount:"+discount);
		 System.out.println("rounded discount:"+roundedDiscount);
		 System.out.println("final price:"+finalAmount);
	}

}
