package com.app.prerna;

import java.util.ArrayList;
import java.util.Iterator;

public class PrernaItr {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		Iterator<Integer>itr=al.iterator();
//		System.out.println(itr.hasNext());
//		System.out.println(itr.next());
//		System.out.println(itr.hasNext());
//		System.out.println(itr.next());
//		System.out.println(itr.hasNext());
//		System.out.println(itr.next());
//		System.out.println(itr.hasNext());
//		System.out.println(itr.next());
//		System.out.println(itr.hasNext());
//		System.out.println(itr.next());
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
