package com.revision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>{
	int age;
	String name;
	
	Student(int age, String name){
		this.age=age;
		this.name=name;
	}
	
	public int compareTo(Student s) {
		if(age==s.age) {
		return 0;
	}else if(age>s.age) {
		return 1;
	}else {
		return -1;
	}
	}

	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}
}
public class ComparablePractice {
	public static void main(String[] args) {
		List<Student>l=new ArrayList<Student>();
		l.add(new Student(24,"Prerna"));
		l.add(new Student(22,"Arpana"));
		l.add(new Student(13,"Rishabh"));
		
		Collections.sort(l);
		System.out.println(l);
	}
	
	
}
