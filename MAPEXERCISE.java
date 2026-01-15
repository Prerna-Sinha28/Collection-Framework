package com.revision;

import java.util.Map;
import java.util.TreeMap;

public class MAPEXERCISE {
	public static void main(String[] args) {
		Map<Integer, String>mp=new TreeMap<>();		
		mp.put(5, "Prerna");
		mp.put(2, "Mini");		
		mp.put(3,"Mini");
		mp.put(1,"Hello");
		System.out.println(mp);
		System.out.println(mp.get(3));
		//mp.remove(3);
		System.out.println(mp.containsKey(1));
		System.out.println(mp.containsValue("Hello"));
		System.out.println(mp.size());
		System.out.println(mp.keySet());
		System.out.println(mp.values());
		System.out.println(mp.entrySet());
		
	}

}
