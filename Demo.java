package com.chmpractice;

import java.util.concurrent.ConcurrentHashMap;

public class Demo {
public static void main(String[] args) {
	ConcurrentHashMap<Integer, String>chm=new ConcurrentHashMap<>();
	chm.put(1, "A");
	chm.put(2, "B");
	chm.put(1, "C");
	chm.putIfAbsent(1, "D");
	System.out.println(chm);
}
}
