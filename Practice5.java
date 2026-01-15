package com.practice;

import java.util.ArrayList;

public class Practice5 {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		Integer[]arr=new Integer[al.size()];
		al.toArray(arr);
		System.out.println(al);
		for(Integer i:arr) {
			System.out.println(i);
		}
	}
}
