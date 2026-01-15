package com.practice;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class Practice7 {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<>();
		al.add(10);
		al.add(10);
		al.add(30);
		al.add(40);
		Set<Integer>s=new LinkedHashSet<>(al);
		System.out.println(s);
		ArrayList<Integer>a=new ArrayList<>(s);
		System.out.println(a);
	}
}
