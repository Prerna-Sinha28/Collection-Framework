package com.practice;

import java.util.Collections;
import java.util.Vector;

public class PracticeVector2 {
	public static void main(String[] args) {
		Vector<String>v=new Vector<>();
		v.add("Shree Vishnu");
		v.add("Shree Ram");
		v.add("Shree Krishna");
		Collections.sort(v);
		System.out.println(v);
		v.reversed();
		System.out.println(v);
	}
}
