package multiThreading;

class MyRunnable implements Runnable {

	@Override
	public void run() {
		
		for (int i = 0; i < 1000; i++) {
			System.out.println("Child Thread " + i);
		}
	}
}

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyRunnable r = new MyRunnable();
		Thread t = new Thread(r);        // r -> Target Runnable
		t.start();

		// Below for loop executed by Main Thread
		for (int i = 8000; i < 9000; i++) {
			System.out.println("Main Thread " + i);
		}
	}
}
