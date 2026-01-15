package com.listpractice;

import java.util.ArrayList;
import java.util.List;

public class ListToArrayConversion {
public static void main(String[] args) {
	List<String>l1=new ArrayList<>();
	l1.add("Prerna");
	l1.add("Arpana");
	l1.add("Rishabh");
	String[]arr=l1.toArray(new String[0]);
	for(String s:arr) {
		System.out.println(s);
	}
}
}
