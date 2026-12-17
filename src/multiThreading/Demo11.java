package multiThreading;

class Display11 {

	public void wish(String name) {

//		;;;;;;;;  Lines of Code

		synchronized (this) {
			for (int i = 1; i < 10; i++) {
				System.out.print("Welcome ");

				try {
					Thread.sleep(1000);
					System.out.println(name);
				} catch (InterruptedException e) {
				}

			}

//			;;;;;;;;  Lines of Code
		}
	}
}

class MyThread11 extends Thread {

	Display11 d;
	String name;

	public MyThread11(Display11 d, String name) {
		super();
		this.d = d;
		this.name = name;
	}

	public void run() {
		d.wish(name);
	}
}

public class Demo11 {

	public static void main(String[] args) {

		Display11 dp = new Display11();

		MyThread11 t1 = new MyThread11(dp, "Pradeep");

		MyThread11 t2 = new MyThread11(dp, "Jalla");

		t1.start();
		t2.start();
	}
}
