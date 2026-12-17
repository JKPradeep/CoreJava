package multiThreading;

class MyThread6 extends Thread {
	
	public void run() {

		for (int i = 1000; i < 2000; i++) {
			System.out.println("Child Thread " + i);
			Thread.yield();
		}
	}
}

public class Demo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyThread6 t = new MyThread6();

		t.start();
		
		for (int i = 80; i < 90; i++) {
			System.out.println("Main Thread " + i);
		}
	}
}
