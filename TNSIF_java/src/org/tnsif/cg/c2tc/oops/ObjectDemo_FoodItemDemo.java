package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItemDemo {
//attribute or variable
	String name;
	double price;
	String category;
	
	void displayDetails()
	{
		System.out.println("Food name:"+name);
		System.out.println("price of food:" +price);
		System.out.println("category of food:"+category);
		System.out.println("------------------");
	}
	
	
	public static void main(String[] args) {
		
		ObjectDemo_FoodItemDemo item1=new ObjectDemo_FoodItemDemo();
		item1.name="veg burger";
		item1.price=128.44;
		item1.category="fast food";
		
		ObjectDemo_FoodItemDemo item2=new ObjectDemo_FoodItemDemo();
		item2.name="chiken burger";
		item2.price=528.44;
		item2.category="best food";


		ObjectDemo_FoodItemDemo item3=new ObjectDemo_FoodItemDemo();
		item3.name="panner burger";
		item3.price=328.44;
		item3.category="waste food";
		
		item1.displayDetails();
		item2.displayDetails();
		item3.displayDetails();
		}

}
