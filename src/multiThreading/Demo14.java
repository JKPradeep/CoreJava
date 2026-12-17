package multiThreading;

class ThreadB2 extends Thread {

	int total = 0;

	public void run() {

		synchronized (this) {
			System.out.println("1. Child Thread starts calculation");
			for (int i = 1; i <= 100; i++) {
				total = total + i;
			}
			System.out.println("2. Child Thread giving Notification");
			this.notify();
		}
	}
}

public class Demo14 {

	public static void main(String[] args) throws InterruptedException {

		ThreadB2 b = new ThreadB2();
		b.start();

		Thread.sleep(10000);
		
// Main Thread is sleep. So Child Thread starts executing -> Notify() also done.. But main - No wait() state
		synchronized (b) {
			System.out.println("3. Main Thread calling wait method");
//			b.wait();    // It will never get Notification => So set time for wait state 
			b.wait(1000);
			System.out.println("4. Main Thread got Notification");
		}
		System.out.println("5..... Total Value "+b.total);
	}
}
