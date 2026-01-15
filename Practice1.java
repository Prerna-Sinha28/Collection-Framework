package com.practice;

import java.util.ArrayList;
import java.util.List;

public class Practice1 {
public static void main(String[] args) {
	List<Integer>l1=new ArrayList<Integer>();
	for(int i=1; i<=10; i++) {
		l1.add(i);
	}
	for(Integer i:l1) {
		if(i%2==0) {
			System.out.println(i);
		}
	}
}
}
