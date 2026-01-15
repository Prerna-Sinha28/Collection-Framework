package com.practice;

import java.util.ArrayList;

public class Practice2 {
	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList<>();
		al.add("Apple");
		al.add("Mango");
		al.add("Guava");
		al.add("Pineapple");
		al.add("Banana");
		al.remove("Apple");
		System.out.println(al);
		al.set(3, "java");
		System.out.println(al);
	}
}
