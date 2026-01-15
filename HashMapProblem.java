package com.chmpractice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class MyTask extends Thread{
	Map<Integer, Integer>map;
	 MyTask(Map<Integer,Integer>map){
		this.map=map;
	}
	public void run() {
		for(int i=0; i<1000; i++) {
			Integer val=map.get(1);
		
		if(val==null) {
			map.put(1, 1);
		}else {
			map.put(1, val++);
		}
	}
}
}
public class HashMapProblem {
public static void main(String[] args)throws Exception {
//	Map<Integer,Integer>map=new HashMap<>();
//	MyTask t1=new MyTask(map);
//	MyTask t2=new MyTask(map);
//	t1.start();
//	t2.start();
//	t1.join();
//	t2.join();
//	System.out.println(map.get(1));
	
	Map<Integer,Integer>map=new ConcurrentHashMap<>();
	MyTask t1=new MyTask(map);
	MyTask t2=new MyTask(map);
	t1.start();
	t2.start();
	t1.join();
	t2.join();
	System.out.println(map.get(1));
	
}
}
