package com.map;

import java.util.WeakHashMap;

class A{
	public String toString() {
		return "Hii Prerna";
		
	}
}
public class WeekHashMapPractice {
public static void main(String[] args) {
	A a1=new A();
	System.out.println("before garbage collector calling");
	WeakHashMap<A,String>whm=new WeakHashMap<>();
	whm.put(a1, "Prerna");
	System.out.println(whm);
	a1=null;
	System.out.println("after garbage collector......");
	System.gc();
	System.out.println(whm);
}
}
