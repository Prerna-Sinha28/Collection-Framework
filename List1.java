package com.app.prerna;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;

public class List1 {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<Integer>();
		al.add(30);
		al.add(20);
		al.add(10);
		al.add(50);
		al.add(40);
	 Collections.sort(al);
	 System.out.println(al);
	 System.out.println("LIST ITERETOR");
	 ListIterator<Integer>li=al.listIterator();
	 System.out.println(li.hasNext());
	 while(li.hasNext()) {
		 System.out.println(li.next());}
		 System.out.println("Backward direction: ");
		 while(li.hasPrevious()) {
			 Object o=li.previous();
			 System.out.println(o);
		 }
	 }
	 
	}


