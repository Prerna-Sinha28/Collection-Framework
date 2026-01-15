package com.practice;

import java.util.ArrayList;

class Student{
	int sId;
	String name;
	int rollNo;
	 
	public Student(int sId, String name, int rollNo) {
		//super();
		this.sId = sId;
		this.name = name;
		this.rollNo = rollNo;
		
	}

	public int getsId() {
		return sId;
	}

	public void setsId(int sId) {
		this.sId = sId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	@Override
	public String toString() {
		return "Student [sId=" + sId + ", name=" + name + ", rollNo=" + rollNo + "]";
	}
	
}
public class Practice9 {
	public static void main(String[] args) {
		ArrayList<Student>al=new ArrayList<>();
		al.add(new Student(10,"Prerna",28));
		al.add(new Student(20,"Mini",27));
		System.out.println(al);
	}

}
