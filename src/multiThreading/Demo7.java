package multiThreading;

class MyThread7 extends Thread {
	
	public void run() {

		for (int i = 0; i < 10; i++) {
			System.out.println("Child Thread " + i);

			try {
				Thread.sleep(2000); // totalTime 20000ms - 20s
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class Demo7 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		MyThread7 t = new MyThread7();

		t.start();
		t.join();
		//t.join(10000); // will wait for 10s only

		for (int i = 80; i < 90; i++) {
			System.out.println("Main Thread " + i);
		}
	}
}
