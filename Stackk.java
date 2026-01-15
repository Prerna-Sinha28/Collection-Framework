package com.app.prerna;

import java.util.Stack;
import java.util.Vector;

public class Stackk {
	public static void main(String[] args) {
		//Vector<Integer>v1=new Stack<>(); here Vector is parent class so we can take object of child class(Stack)in parent class
		Stack<Integer>s1=new Stack<>();
		s1.push(10);
		s1.push(20);
		s1.push(30);
		s1.push(40);
		s1.push(50);
		System.out.println(s1);
		System.out.println(s1.search(50));
		System.out.println(s1.search(30));
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.search(40));
		System.out.println(s1.search(50));
	}

}
