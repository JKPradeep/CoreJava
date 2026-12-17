package multiThreading;

class MyThread1 extends Thread {
	
	public void run() {
		System.out.println("Run method " + Thread.currentThread().getName());
	}
}

public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Main method " + Thread.currentThread().getName()); // main

		MyThread1 t = new MyThread1();
		t.start();
//		System.out.println("Run method " +t.getName()); // Thread-0

		// Changing main Thread Name
		Thread.currentThread().setName("pkThread");
		System.out.println(Thread.currentThread().getName()); // pkThread

//		System.out.println(10/0);
	}
}
