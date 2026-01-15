package com.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MaptoList {
	public static void main(String[] args) {	
	Map<String,Integer>hm=new HashMap<>();
	hm.put("A",1);
	hm.put("B",2);
	hm.put("C",3);
	List<Integer>l1=new ArrayList<>(hm.values());
	System.out.println(l1);
	}
}
