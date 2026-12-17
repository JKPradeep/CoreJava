package exceptionHandling.throwthrows;

public class withTryCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			System.out.println(10 / 0);
		} catch (ArithmeticException e) {
			System.out.println(e);
		}
		
		System.out.println("Out");
	}

}
