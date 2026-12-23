package org.tnsif.cg.c2tc.collection;

import java.util.LinkedList;
//example for linkedd list 
public class LInkedListDemo {

	public static void main(String[] args) {
         LinkedList<String> history=new LinkedList();
         history.add("google.com");
         history.add("youtube.com");
         history.addFirst("Home");
         history.addLast("gmail.com");
         System.out.println("BrowserList :"+history);
         System.out.println("First :"+history.getFirst());
         System.out.println("last :"+history.getLast());
         
         history.removeFirst();
         history.removeLast();
         System.out.println("after removing :"+history);
         
	}

}
