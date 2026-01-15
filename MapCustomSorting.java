package com.map;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

class Student{
	String name;
	int id;
	public Student(String name, int id) {
		this.name=name;
		this.id=id;
	}
	public String toString() {
		return id+" "+name;
	}
}
public class MapCustomSorting{
public static void main(String[] args) {
	Student s1=new Student("Prerna", 101);
	Student s2=new Student("Arpana",102);
	Student s3=new Student("Rishabh",103);
	Map<Student,Integer>mp=new TreeMap<>(Comparator.comparingInt((Student s)->s.name.length()).thenComparing(s->s.name));
	mp.put(s1,25);
	mp.put(s2,23);
	mp.put(s3, 15);
	System.out.println(mp);
}
}
