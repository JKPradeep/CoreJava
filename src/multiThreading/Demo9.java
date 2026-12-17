package multiThreading;

class Thread9 extends Thread {

	public void run() {

		try {
			for (int i = 1; i < 10; i++) {
				System.out.println("Lazy Thread" + i);
				Thread.sleep(1000);
			}
		} catch (InterruptedException e) {
			System.out.println("Thread Got Interrupted");
		}

	}
}

public class Demo9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Thread9 t = new Thread9();   
		t.start();			// Child Thread 

		t.interrupt();   // Interruption  // main Thread
		
//		System.out.println("End of main Thread");
	}

}
