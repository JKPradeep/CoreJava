package multiThreading;

class ThreadB extends Thread {

	int total = 0;

	public void run() {

		for (int i = 1; i <= 100; i++) {
			total = total + i;
		}
		this.notify();
		
		// 10000 lines of Code
	}
}

public class Demo12 {

	public static void main(String[] args) throws InterruptedException {

		ThreadB b = new ThreadB();
		b.start(); // Child Thread - Perform Updation

//		Thread.sleep(0, 1);    // 0ms 1ns   // Main Thread
//		b.join();  	 // Main Thread

		b.wait(); // Main Thread

		// Child Thread has to Perform Updation. Main Thread expecting that Updation
		
		System.out.println(b.total); // Main Thread - Expecting that Updation

	}

}
