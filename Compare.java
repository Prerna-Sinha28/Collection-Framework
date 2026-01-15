package com.revision;


	import java.util.*;

	class Student1 implements Comparable<Student1> {
	    int age;
	    String name;

	    Student1(int age, String name) {
	        this.age = age;
	        this.name = name;
	    }

	    // Natural Sorting: sort by age
	    @Override
	    public int compareTo(Student1 s) {
	        return this.age - s.age;  // Ascending order
	    }

	    @Override
	    public String toString() {
	        return age + " - " + name;
	    }
	}
	
	public class Compare {
	    public static void main(String[] args) {
	        List<Student1> list = new ArrayList<>();
	        list.add(new Student1(24, "Rahul"));
	        list.add(new Student1(21, "Prerna"));
	        list.add(new Student1(23, "Aman"));

	        Collections.sort(list); // Comparable used here

	        System.out.println(list);
	    }
	}


