package org.tnsif.cg.c2tc.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {
	 public static void main(String[] args) {
    	 
    	List<String> student=new ArrayList<>();
    	student.add("Ravi");
    	student.add("priya");
    	student.add("Mohan");
    	student.add("Tejas");
    	student.add(1,"anita");
    	System.out.println("List"+student);
    	System.out.println("index 2:" +student.get(2));
    	student.set(2, "pawan");
    	student.remove("tejas");
    	System.out.println("Update list :"+student);
    	System.out.println("has anita :"+student.contains("anita"));
    		System.out.println("Size :"+student.size());
    		Collections.sort(student);
    		System.out.println("Sorted list :"+student);
     }
}
