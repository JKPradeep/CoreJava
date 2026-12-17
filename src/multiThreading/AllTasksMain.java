package multiThreading;

import java.time.Instant;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

class Task1 extends Thread {

	public void run() {

		for (int i = 1; i < 51; i++) {
			System.out.println("TASK1 : " + i);
		}

	}

}

class Task2 extends Thread {

	public void run() {
		for (int i = 51; i < 101; i++) {
			System.out.println("TASK2 : " + i);
		}
	}

}

class Task3 implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 101; i < 151; i++) {
			System.out.println("TASK3 : " + i);
		}
	}

}

public class AllTasksMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LocalTime start = LocalTime.now();
		Instant istart = Instant.now();

		Task1 t1 = new Task1();
		t1.start();

		Task2 t2 = new Task2(); // extends Thread Class
		t2.start();

		Task3 t3 = new Task3(); // implements Runnable Interface
		Thread t = new Thread(t3);
		t.start();

		LocalTime end = LocalTime.now();
		Instant iend = Instant.now();

//		Duration totalTimeTaken = Duration.between(istart, iend);

		System.out.println(ChronoUnit.NANOS.between(start, end));
		System.out.println(ChronoUnit.NANOS.between(istart, iend));

		long timeTaken = ChronoUnit.NANOS.between(istart, iend);
		System.out.println(timeTaken);

	}

}
