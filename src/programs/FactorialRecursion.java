package programs;

import java.util.Scanner;

public class FactorialRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num = new Scanner(System.in).nextInt();

		int result = 1;

		for (int i = num; i > 0; i--) {
			result = result * i;
		}

		System.out.println(result);
		
		System.out.println("recursion " + recMultiply(num));
	}

	public static int recMultiply(int n) {
		if (n == 0)
			return 1;

		return n * recMultiply(n - 1);
	}

}
