package org.tnsif.cg.c2tc.statickeyworddemontation;

class BillUtil
{
	 static double calculateGST(double amount,double gstPercent)
	 {
		 return amount*gstPercent/100;
	 }

	 static double getTotal(double amount,double gstPercent)
	 {
		 return amount+calculateGST(amount,gstPercent);
	 }
}
public class StaticOnMethod {

	public static void main(String[] args) {
		System.out.println("Item1 gst: "+BillUtil.calculateGST(1000, 18));
		System.out.println("Item1 total: "+BillUtil.getTotal(1000, 18));
		System.out.println("-----------------------------------------");

		System.out.println("Item2 gst: "+BillUtil.calculateGST(2000, 18));
		System.out.println("Item2 total: "+BillUtil.getTotal(2000, 18));
		System.out.println("-----------------------------------------");
	}

}
