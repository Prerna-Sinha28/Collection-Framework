package com.chmpractice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class IterationExample {
public static void main(String[] args) {
	ConcurrentHashMap<Integer,String>map=new ConcurrentHashMap<>();
	map.put(1, "A");
	map.put(2, "B");
	for(Map.Entry<Integer, String>e: map.entrySet()) {
		map.put(3, "c");
		System.out.println(e.getKey()+" "+e.getValue());
	}
}
}
