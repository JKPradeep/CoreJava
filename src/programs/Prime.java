package programs;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 2 3 5 7 11 13

		int n = new Scanner(System.in).nextInt();

		if (PrimeCheck.primeTest(n))
			System.out.println("PrimeNo");
		else
			System.out.println("Not PrimeNo");
	}

}
