package com.practice;

import java.util.ArrayList;
import java.util.Iterator;

public class Practice8 {
	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList<>();
		al.add("Prerna");
		al.add("Sinha");
		
		Iterator<String>itr=al.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
