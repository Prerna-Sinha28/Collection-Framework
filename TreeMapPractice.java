package com.revision;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapPractice {
	public static void main(String[] args) {
		//NATURAL SORTING
		TreeMap<String,Integer>tmp=new TreeMap<>();
		tmp.put("hello", 1);
		tmp.put("prerna", 2);
		tmp.put("jaipur", 4);
		tmp.put("Bihar", 5);
		System.out.println(tmp);
			
		//CUSTOM SORTING
		TreeMap<String,Integer>tm=new TreeMap<>(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
		tm.put("hello", 1);
		tm.put("prerna", 2);
		tm.put("jaipur", 4);
		tm.put("Biharrrrrr", 5);
		System.out.println(tm);
			
	}

}
