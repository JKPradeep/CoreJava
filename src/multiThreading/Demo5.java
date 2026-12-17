package multiThreading;

class MyThread5 extends Thread {
	public void run() {

		for (int i = 0; i < 10; i++) {
			System.out.println("Child Thread " + i);
		}
	}
}

public class Demo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyThread5 t = new MyThread5();
		t.setPriority(9);
//		t.setPriority(3);
		System.out.println(Thread.currentThread().getPriority());
		System.out.println(t.getPriority());
		t.start();

		for (int i = 80; i < 90; i++) {
			System.out.println("Main Thread " + i);
		}
	}
}


// Some OS it may not work - Need to get Patch

