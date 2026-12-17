package java8Features.MethodRefn;

public class RunnableGeneral implements Runnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RunnableGeneral rg = new RunnableGeneral();
		Thread t1 = new Thread(rg);
		t1.start();

		for (int i = 1; i < 10; i++) {
			System.out.println("Main1 Thread " + i);
		}
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 1; i < 10; i++) {
			System.out.println("ChilD1 Thread " + i);
		}
	}

}
