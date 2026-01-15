package com.revision;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class MapPractice {
	
	public static void main(String[] args) {
	 Map<String,Integer>check=new HashMap<>();
	 String s1=new String("Java");
	    String s2=new String("Java");
	    String s3="Java";
	    String s4="Java";
	    check.put(s1,1);
	    check.put(s2,2);
	    check.put(s3,3);
	    check.put(s4,4);
		
			System.out.println(check);
 		
		IdentityHashMap<String,Integer>check2=new IdentityHashMap<>();
		 
		String s11=new String("Java");
		String s22=new String("Java");
	    String s33="Java";
	    String s44="Java";
		    check2.put(s11, 1);
		    check2.put(s22,2);
		    check2.put(s33,3);
		    check2.put(s44,4);
			System.out.println(check2);

		
		} 
		}

