package com.app.prerna;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;
import java.util.Vector;

public class VectorItr {
	public static void main(String[] args) {
		Vector<Integer>vl=new Vector<Integer>();
		System.out.println(vl.capacity());
		System.out.println(vl.isEmpty());
		vl.add(20);
		vl.add(10);
		vl.add(50);
		vl.add(30);
		vl.add(40);
		vl.add(60);
		vl.add(70);
		vl.add(80);
		vl.add(90);
		vl.add(100);
		vl.add(110);
		Collections.sort(vl);
		System.out.println(vl);
		System.out.println(vl.isEmpty());
		System.out.println(vl.capacity());
		System.out.println(vl.contains(100));
		System.out.println(vl.indexOf(110));
		System.out.println(vl.firstElement());
		System.out.println(vl.lastElement());
		ListIterator<Integer>listitr=vl.listIterator();
		System.out.println("Forward Direction: ");
		while(listitr.hasNext()) {
			Object o1=listitr.next();
			System.out.println(o1);}
			System.out.println("Backward direction: ");
			while(listitr.hasPrevious()) {
				Object o2=listitr.previous();
				System.out.println(o2);
			}
			
		}
	}


