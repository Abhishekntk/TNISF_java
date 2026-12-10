package org.tnsif.cg.c2tc.javabasic;
// food delivery
public class DataTypeDemo {
	public static void main(String[] args) {
		//primitive DataType
		int orderId=101;
		double price=299.99;
		boolean isDelivered=false;
		 char rating='a';
		  float deliveryDistance=5.3f;
		   long deliveryBoyMobile=9876534545L;
		   byte deliverTime=45;
		   short resturantID=12;
		   
		   //non primitive DataType
		    String CustomerName="Anjali";
		    String[]foodItems= {"Burger","Fries","Coke","biriyani"};7
		    
		    System.out.println("Order Summery");
		    System.out.println("Customer Name: + CustomerName");
		  
		    System.out.println("orderId:"+orderId);
		    System.out.println("resturantID:"+ resturantID);
		    System.out.println("eliveryBoy Contact:"+deliveryBoyMobile);
		    System.out.println("Food Item:");
		    //for loop is using to enhancing  every item one by one
		    for(String item:foodItems)
		    {
		    	System.out.println("-"+item);
		    }
		    System.out.println("Total price:"+price);
		    System.out.println("Delivery Distance:"+deliveryDistance);
		    System.out.println("Excpected Time:"+deliverTime);
		    System.out.println("IsDeliverd:"+isDelivered);
		    System.out.println("Rating:"+rating);
		    
		    
		    
	}

}
