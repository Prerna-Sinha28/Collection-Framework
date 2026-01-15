package com.app.prerna;

import java.util.LinkedHashSet;

public class Sett {
	public static void main(String[] args) {
		//Set<String>s1=new HashSet<>();//it doest not follow sorting order
		
//		s1.add("India");	
//		s1.add("USA");
//		s1.add("China");
//		s1.add("Russia");
//		s1.add("Nepal");
//		System.out.println(s1);
//		
		LinkedHashSet<String>l1=new LinkedHashSet();//It follow insertion order
		l1.add("Prerna");
		l1.add("Sinha");
		l1.add("Arpana");
		System.out.println(l1);
	}

}
