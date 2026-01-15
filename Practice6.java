package com.practice;

import java.util.ArrayList;
import java.util.Collection;

public class Practice6 {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<>();
		al.add(1);
		al.add(2);
		ArrayList<Integer>a=new ArrayList<>();
		a.add(3);
		a.add(4);
		al.addAll(a);
		System.out.println(al);
		}
}
