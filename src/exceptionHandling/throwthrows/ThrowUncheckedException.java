package exceptionHandling.throwthrows;

public class ThrowUncheckedException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age = 11;
		
		if (age < 18)
		{
			throw new ArithmeticException("Not Eligible to Vote !!!");
		}
		else
		{
			System.out.println("Welcome Voter !!!");
		}

		System.out.println("Voter Details");
		// 50 lines
	}

}
