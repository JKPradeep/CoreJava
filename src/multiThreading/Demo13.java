package multiThreading;

class ThreadB1 extends Thread {

	int total = 0;

	public void run() {

		synchronized (this) {
			System.out.println("2. Child Thread starts calculation");
			for (int i = 1; i <= 100; i++) {
				total = total + i;
			}
			System.out.println("3. Child Thread giving Notification");
			this.notify();
		}
	}
}

public class Demo13 {

	public static void main(String[] args) throws InterruptedException {

		ThreadB1 b = new ThreadB1();
		b.start();

		// Main Thread executes First 
		synchronized (b) {
			System.out.println("1. Main Thread calling wait method");
			b.wait();
			System.out.println("4. Main Thread got Notification");
		}
		System.out.println("5..... Total Value "+b.total);
	}
}
