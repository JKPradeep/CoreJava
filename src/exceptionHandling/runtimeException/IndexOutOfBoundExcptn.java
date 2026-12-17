package exceptionHandling.runtimeException;

public class IndexOutOfBoundExcptn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] ary = new int[5]; // Declaration and Instantiation

		try {
			ary[0] = 10; // Initialization
			ary[1] = 20;
			ary[2] = 30;
			ary[3] = 40;
			ary[4] = 50;

			ary[5] = 60; // ArrayOutOfException
		} catch (Exception e) {
			System.out.println(e);
		}

		System.out.println("Ending");
	}

}
