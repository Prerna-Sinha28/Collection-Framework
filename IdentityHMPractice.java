package com.map;

import java.util.IdentityHashMap;

public class IdentityHMPractice {
public static void main(String[] args) {
	IdentityHashMap<String,Integer>idm=new IdentityHashMap<>();
	String s1=new String("JAVA");
	String s2=new String("Java");
	String s3="JAVA";
	String s4="JAVA";
	idm.put(s1, 1);
	idm.put(s2,2);
	idm.put(s3, 3);
	idm.put(s4, 4);
	System.out.println(idm);
}
}
