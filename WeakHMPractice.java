package com.revision;
import java.util.HashMap;
import java.util.WeakHashMap;
class Driver{
	@Override
	public String toString() {
		return "Hii";
	}
}
public class WeakHMPractice extends Driver{
	public static void main(String[] args) {
		//HASHMAP SE GARBAGE COLLECTOR KO USE KARNA
		HashMap<Driver,String>hm=new HashMap<>();
		Driver d=new Driver();
		hm.put(d, "Prerna");
		System.out.println("before garbage collector called...."+hm);
		d=null;
		System.gc();
		System.out.println("After garbage collector called..."+hm);
		
		//WEAKHASHMAP PRACTICE
		WeakHashMap<Driver, String>whm=new WeakHashMap<>();
		Driver d1=new Driver();
		whm.put(d1, "Prerna");
		System.out.println("before garbage collector calling...."+whm);
		d1=null;
		System.gc();
		System.out.println("After Garbage collector calling...."+whm);		
	}
}
