package org.tnsif.cg.c2tc.collection;

import java.util.Stack;

public class StackMethod {

	public static void main(String[] args) {
	     Stack<String> stackobj=new Stack<>();
	     stackobj.push("Type a");
	     stackobj.push("Type b");
	     stackobj.push("delete c");
	     System.out.println("stack :"+stackobj);
	     System.out.println("Peek :"+stackobj.peek());
	     System.out.println("Remove the element :"+stackobj.pop());
			System.out.println("Remove the element :"+stackobj.pop());
			System.out.println("Remaining :"+stackobj);
			System.out.println("Is stack Empty :"+stackobj.isEmpty());

	}

}
