package programs;

public class PrimeCheck {

	public static boolean primeTest(int n) {

//		if(n < 2)
//			return false;

		if (n == 2 || n == 3)
			return true;
		if (n % 2 == 0)
			return false;

		int s = (int) Math.sqrt(n);

		for (int i = 3; i <= s; i += 2) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

}
