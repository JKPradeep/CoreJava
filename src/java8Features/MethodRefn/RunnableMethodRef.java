package java8Features.MethodRefn;

public class RunnableMethodRef {

//	public static void m1() {
	public void m1() {
		for (int i = 1; i < 10; i++) {
			System.out.println("ChilD3 Thread " + i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Runnable r = RunnableMethodRef::m1; // If m1 is static
		RunnableMethodRef rm = new RunnableMethodRef();
		Runnable r = rm::m1;

		Thread t3 = new Thread(r);
		t3.start();

		for (int i = 1; i < 10; i++) {
			System.out.println("Main3 Thread " + i);
		}

	}

}
