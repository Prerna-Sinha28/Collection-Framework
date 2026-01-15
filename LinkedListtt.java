package com.app.prerna;

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListtt {
	public static void main(String[] args) {
		LinkedList<Integer>l1=new LinkedList<>();
		System.out.println(l1.isEmpty());
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
		System.out.println(l1);
		System.out.println(l1.isEmpty());
		System.out.println(l1.indexOf(50));
		ListIterator<Integer>lit=l1.listIterator();
		System.out.println("Forward direction: ");
		while(lit.hasNext()) {
			Object o1=lit.next();
			System.out.println(o1);
		}
		System.out.println("Backward direction: ");
		while(lit.hasPrevious()) {
			Object o2=lit.previous();
			System.out.println(o2);
		}
	}

}
