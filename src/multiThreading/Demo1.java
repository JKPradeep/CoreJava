package multiThreading;

class MyThread extends Thread {
	
	public void run() {

		for (int i = 0; i < 1000; i++) {
			System.out.println("Child Thread " + i);
		}
	}
}

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyThread t = new MyThread();

		t.start();                  
//		t.run(); // should not use
		
//		t.start();       // java.lang.IllegalThreadStateException - After Starting a Thread, if we start again

		for (int i = 8000; i < 9000; i++) {
			System.out.println("Main Thread " + i);
		}
	}
}
