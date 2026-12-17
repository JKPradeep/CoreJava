package exceptionHandling.runtimeException;

public class ArithmeticExcptn {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		int a = 4;
//		int b = 2;
		int b = 0;

		try {
			int c = a / b;
			System.out.println(c);
		} catch(ArithmeticException e){
//			throw new ArithmeticException();
			throw new Exception();
		} catch (Exception e) {
			e.printStackTrace();	
		} 
		
		


		
		int d = 8;
		int e = 9;
		int f = d + e;
		System.out.println("Pradeep" + f);

	}

}
