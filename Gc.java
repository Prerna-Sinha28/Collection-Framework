package com.revision;

class A{
	A(){
		System.out.println("Constructor calling.....");
	}
	 public void finalize() {
		System.out.println("garbage destroy.....");
	}
}
public class Gc extends A {
	public static void main(String[] args) {
		A a1=new A();
		a1=null;
		System.gc();
	}

}
