package org.tnsif.cg.c2tc.oops;

class ShopBill
{
  double calculateBill(double price) {
	  
	  return price;
  }	
 double calculateBill(double price,int quantity) {
	  
	  return price*quantity;
  }	
 double calculateBill(double price,int quantity,double discount) {
	  
	 double total=price*quantity;
	  return total-(total-discount/100);
 }	
  
}

public class MethodOverLoadingDemo {

	public static void main(String[] args) {
		ShopBill sb=new ShopBill();
		System.out.println("single item bill: "+sb.calculateBill(100));
		System.out.println(" bill for 3 item: "+sb.calculateBill(100, 3));
		System.out.println(" the discount is10%: "+sb.calculateBill(100, 3,10));
	}

}
