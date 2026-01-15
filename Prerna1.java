package com.app.prerna;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Prerna1 {


public static void main(String[] args) {
	ArrayList<Integer>al=new ArrayList<Integer>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	al.add(50);
	Iterator<Integer>itr=al.iterator();
	System.out.println("Forward direction");
	ListIterator<Integer>listitr=al.listIterator();
	while(listitr.hasNext()) {
		Object o1=listitr.next();
		System.out.println(o1);
	}
	System.out.println("Backward direction");
	while(listitr.hasPrevious()) {
		Object o2=listitr.previous();
		System.out.println(o2);
	}
	
}
}
