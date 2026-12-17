package multiThreading;

class MyThread8 extends Thread {

	static Thread mt;

	public void run() {

		try {
			mt.join();
//			mt.join(1000);
		} catch (InterruptedException e1) {}

		for (int i = 0; i < 10; i++) {
			System.out.println("Child Thread " + i);
		}
	}
}

public class Demo8 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		MyThread8.mt = Thread.currentThread(); // mainThread

		MyThread8 t = new MyThread8(); // child Thread

		t.start();
		
//		t.join();   // Deadlock situation

		for (int i = 80; i < 90; i++) {
			System.out.println("Main Thread " + i);
			Thread.sleep(2000);
		}
	}
}
