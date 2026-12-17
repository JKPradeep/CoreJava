package multiThreading;

class MyRunnableP implements Runnable {

	public void run() {

		for (int i = 0; i < 10; i++) {
			System.out.println("Child Thread " + i);
		}
	}
}

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyRunnableP m = new MyRunnableP();
		Thread t = new Thread(m);
		t.start();

		for (int i = 20; i < 30; i++) {
			System.out.println("Main Thread " + i);
		}
	}
}
