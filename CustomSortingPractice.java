package com.setpractice;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class Customer{
	int id;
	String name;
	public Customer(int id, String name) {
		this.id=id;
		this.name=name;
	}
	public String toString() {
		return id+" "+name;
	}
}
public class CustomSortingPractice {
public static void main(String[] args) {
	Set<Customer>st=new TreeSet<>(Comparator.comparing((Customer c)->c.name));
	st.add(new Customer(10,"PRERNA"));
	st.add(new Customer(20,"Arpana"));
	System.out.println(st);
}
}
