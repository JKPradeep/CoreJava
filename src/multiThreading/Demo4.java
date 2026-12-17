package multiThreading;

class MyThread4 extends Thread {

}

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(Thread.currentThread().getPriority());
		Thread.currentThread().setPriority(7);
		System.out.println(Thread.currentThread().getPriority());

		MyThread4 t = new MyThread4();
		System.out.println(t.getPriority()); // Inherited from Parent Thread

		// MyThread4 t = new MyThread4();
		// Parent Class : Thread Class
		// Which Thread Executes this line : Parent Thread : main Thread
	}

}
