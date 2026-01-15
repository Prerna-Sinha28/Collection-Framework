package com.app.prerna;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class HashSett {
	public static void main(String[] args) {
		HashSet<Integer>hs=new HashSet<>();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		System.out.println(hs);
		//hs.remove(40);
		//System.out.println(hs);
//		int num;
//		System.out.println("Enter the number: ");
//		Scanner sc=new Scanner(System.in);
//		num=sc.nextInt();
//		if(hs.contains(num)) {
//			System.out.println(num+" number is present" );
//		}else {
//			System.out.println("not present");
			Iterator<Integer>itr=hs.iterator();
			while(itr.hasNext()) {
				System.out.println(itr.next());
			}
		}
	}


