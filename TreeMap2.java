package com.revision;

import java.util.Comparator;
import java.util.TreeMap;

class Student11{
	int age;
	String name;
	int id;
	
	Student11(int age, String name, int id){
		this.age=age;
		this.name=name;
		this.id=id;
	}
	public String toString() {
		return name+" "+age+" "+id;
	}
}
public class TreeMap2 {
	public static void main(String[] args) {
		Student11 s1=new Student11(25,"Prerna",100);
		Student11 s2=new Student11(24,"Mini", 101);
		Student11 s3=new Student11(5,"noorie", 99);
		TreeMap<Student11, String>tm=new TreeMap<>(Comparator.comparingInt((Student11 s)->s.age).thenComparing(s->s.name).thenComparingInt(s->s.id));
		tm.put(s1, "hii");
		tm.put(s2, "Hii");
		tm.put(s3, "heyy");
		System.out.println(tm);
		
	}
	

}
