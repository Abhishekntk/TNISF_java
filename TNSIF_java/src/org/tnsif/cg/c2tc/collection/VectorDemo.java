package org.tnsif.cg.c2tc.collection;

import java.util.Vector;
public class VectorDemo {

	public static void main(String[] args) throws InterruptedException {
	 Vector<String> users=new Vector<>();
	 
	 users.add("Ravi");
	 users.add("Priya");
	 users.add("Kumar");
	 Thread t1=new Thread(()->{
		 System.out.println("Thread1 reading:"+users.get(0));
	 });
	 Thread t2=new Thread(()->{
		 users.set(1, "Anita");
		 System.out.println("Thread2 updated user");
	 });
	 Thread t3=new Thread(()->{
		 
		 System.out.println("Thread3 checking :"+users.contains("Kumar"));
	 });
          
	 t1.start();
	 t2.start();
	 t3.start();
	 
	 t1.join();
	 t2.join();
	 t3.join();
	 
	 System.out.println("final user :"+users);
	}

}
