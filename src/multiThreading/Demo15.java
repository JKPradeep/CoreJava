package multiThreading;

class A {

	public synchronized void d1(B b) {
		System.out.println("Thread1 starts Execution of d1() method");

		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
		}
		System.out.println("Thread1 trying to call b.last()");
		b.last();
	}

	public synchronized void last() {
		System.out.println("Inside A, this is last() method");
	}
}

class B {

	public synchronized void d2(A a) {
		System.out.println("Thread2 starts Execution of d2() method");

		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
		}
		System.out.println("Thread2 trying to call a.last()");
		a.last();
	}

	public synchronized void last() {
		System.out.println("Inside B, this is last() method");
	}
}

class DeadLock extends Thread {

	A a = new A();
	B b = new B();

	public void m1() {

		this.start();
		a.d1(b);			// main Thread
	}

	public void run() {
		b.d2(a);		   // child Thread
	}
}

public class Demo15 {

	public static void main(String[] args) {

		DeadLock d = new DeadLock();
		d.m1();
	}

}
