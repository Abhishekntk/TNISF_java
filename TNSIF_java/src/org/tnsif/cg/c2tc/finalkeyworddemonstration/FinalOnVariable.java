package org.tnsif.cg.c2tc.finalkeyworddemonstration;


public class FinalOnVariable {

	public static void main(String[] args) {
        final String BankNAme="icici Bank";
        final double MinBalance=1000;
        final long accountNumber=1001;
        
        double balance=5000;
        double withdrawAmount=4000;
        
        System.out.println("Bank: "+BankNAme);
        System.out.println("account no: "+accountNumber);
        
        if(balance-withdrawAmount>=MinBalance)
        {
        	balance=balance-withdrawAmount;
        	System.out.println("withdraw: "+withdrawAmount);
        }
        else 
        {
        	System.out.println("insufficient balance");
        }
        System.out.println("balance: "+balance);
	}

}
