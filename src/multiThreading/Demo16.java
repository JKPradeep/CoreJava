package multiThreading;

class MyThread16 extends Thread {

	public void run() {

		for (int i = 0; i < 10; i++) {
			System.out.println("Child - Daemon " + i);

			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			}
		}
	}
}

public class Demo16 {

	public static void main(String[] args) {

		System.out.println(Thread.currentThread().isDaemon());

//		Thread.currentThread().setDaemon(true);
//		Once Thread Started, We can't change the state of Thread.

		MyThread16 t = new MyThread16();
		System.out.println(t.isDaemon());
		t.setDaemon(true);

		System.out.println(t.isDaemon());
		t.start();
		System.out.println("Main Thread ends");
//		Whenever Last NonDaemonThread is terminated, Automatically all Daemon Threads will be terminated 
	}

}
