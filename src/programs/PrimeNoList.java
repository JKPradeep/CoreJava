package programs;

public class PrimeNoList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 20;

		for (int i = 2; i <= n; i++) {
			if(checkprime(i))
				System.out.println(i);
		}

	}

	static boolean checkprime(int i) {

		if (i % 2 == 0)
			return false;
		if (i == 2 || i == 3)
			return true;
		int s = (int) Math.sqrt(i);
		for (int j = 3; j <= s; j += 2) {
			if (i % j == 0)
				return false;
		}

		return true;
	}

}
