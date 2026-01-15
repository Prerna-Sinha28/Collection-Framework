package com.practice;

import java.util.ArrayList;
import java.util.Collections;

public class Practice10 {
	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList<>();
		al.add(20);
		al.add(30);
		al.add(90);
		al.add(30);
		//Collections.frequency(al, 30);
		al.indexOf(90);
		System.out.println(al.indexOf(30));
		System.out.println(al.lastIndexOf(30));
	}
}
