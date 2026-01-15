package com.practice;

import java.util.Vector;

public class PractiveVector1 {
	public static void main(String[] args) {
		Vector<Integer>v1=new Vector<>();
		v1.add(10);
		v1.add(20);
		v1.add(30);
		v1.add(0,5);
		System.out.println(v1);
		v1.remove(2);
		System.out.println(v1);
		v1.set(2, 100);
		System.out.println(v1);
		System.out.println(v1.contains(200));
		//System.out.println(check);
	}
}
