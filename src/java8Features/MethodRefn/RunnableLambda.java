package java8Features.MethodRefn;

public class RunnableLambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Runnable r = () -> {
			for (int i = 1; i < 10; i++) {
				System.out.println("ChilD2 Thread " + i);
			}
		};

		Thread t2 = new Thread(r);
		t2.start();

		for (int i = 1; i < 10; i++) {
			System.out.println("Main2 Thread " + i);
		}
	}

}
