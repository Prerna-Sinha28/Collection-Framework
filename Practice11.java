package com.practice;

import java.util.Collections;
import java.util.LinkedList;
import java.util.ListIterator;

public class Practice11 {
	public static void main(String[] args) {
		LinkedList<String>l1=new LinkedList<>();
		l1.add("Prerna");
		l1.add("Arpana");
		l1.add("Rishabh");
		System.out.println(l1);
		l1.addFirst("Sinha");
		l1.addLast("Hii");
		System.out.println(l1);
		l1.remove();
		l1.removeLast();
		System.out.println(l1);
		ListIterator<String>litr=l1.listIterator();
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
			
		}
		Collections.reverse(l1);
		System.out.println(l1);
	}
}
