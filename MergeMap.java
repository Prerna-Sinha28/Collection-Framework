package com.revision;

import java.util.LinkedHashMap;
import java.util.Map;

public class MergeMap {
	public static void main(String[] args) {
		Map<Integer,Integer>mp=new LinkedHashMap<>();
		mp.put(1,2);
		mp.put(2, 4);
		mp.put(3, 6);
		mp.put(4, 8);
		mp.put(5, 10);
		
		Map<Integer,Integer>mp1=new LinkedHashMap<>();
		mp1.put(6, 12);
		mp1.put(7, 14);
		mp.putAll(mp1);
		System.out.println(mp);
	}
}
