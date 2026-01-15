package com.practice;

import java.util.ArrayList;
import java.util.Collections;

public class Practice4 {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(50);
		al.add(70);
		al.add(5);
		Collections.sort(al);
		System.out.println(al);
		Collections.sort(al,Collections.reverseOrder());
		System.out.println(al);
	}
}
