package exceptionHandling.throwthrows;

public class ThrowUncheckedExceptionThrows {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		int age = 13;
		
		if (age < 18)
		{
			throw new Exception("Not Eligible to Vote !!!");
		}
		else
		{
			System.out.println("Welcome Voter !!!");
		}

		System.out.println("Voter Details");
	}

}
