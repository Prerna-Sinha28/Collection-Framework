package com.app.prerna;

import java.util.ArrayList;
import java.util.Iterator;

public class List {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(2,1111);
		al.remove(2);
		System.out.println(al);
		System.out.println(al.size());
		System.out.println(al.indexOf(50));
	    System.out.println("USING ITERETOR");
	    Iterator<Integer>itr=al.iterator();
	    while(itr.hasNext()) {
	    	System.out.println(itr.next());
	    	
	    }
	    System.out.println(itr.hasNext());
	}

}
