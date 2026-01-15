package com.revision;
class Car implements Runnable{
    public synchronized void run(){
        try{
        System.out.println(Thread.currentThread().getName()+" Parking me aa jaao");
        Thread.sleep(2000);
        System.out.println(Thread.currentThread().getName()+" Car me baith jaao");
        Thread.sleep(2000);
        System.out.println(Thread.currentThread().getName()+" Drive karlo");
        Thread.sleep(2000);
        System.out.println(Thread.currentThread().getName()+" Wapas aa jaao bahut ghum liye..");
        Thread.sleep(2000);
        }
        catch(Exception e){
            System.out.println("Some problem Occur");
        }
    }
}
public class Driver extends Car
{
    public static void main(String[] args) {
    Car c=new Car();
    Thread t1=new Thread(c);
    t1.setName("Son-1");
    Thread t2=new Thread(c);
    t2.setName("Son-2");
    Thread t3=new Thread(c);
    t3.setName("Son-3");
    t1.start();
    t2.start();
    t3.start();

	}
}