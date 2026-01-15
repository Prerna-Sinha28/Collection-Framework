package com.map;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class HashMapCollision {
	public static void main(String[] args) {
		
	
	Map<String,Integer>hm=new HashMap<>();
	hm.put("A",1);
	hm.put("B",2);
	hm.put("C",3);
	System.out.println(hm);
	//String max=Collections.max(hm.keySet());
	//System.out.println(max);
	System.out.println(hm.containsKey("A"));
	}
	}
	

