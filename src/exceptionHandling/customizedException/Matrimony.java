package exceptionHandling.customizedException;

public class Matrimony {

//	public static void main(StringDemo[] args) throws TooOldException, TooYoungException {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age = 17;
		
		if(age > 60)
		{
			throw new TooOldException("Marriage age is Over");
		}
		else if(age < 18)
		{
			throw new TooYoungException("Not Marriage age");
		}
		else
		{
			System.out.println("Thanks for Registration !!!");
		}
		
		// 50 lines

	}

}
