package programs;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try (Scanner scanner = new Scanner(System.in)) {
			int num = scanner.nextInt();

			if (isArmStrong(num))
				System.out.println(num + " is Armstrong");
			else
				System.out.println(num + " is Not Armstrong");
		}
	}

	public static boolean isArmStrong(int num) {

		double result = 0;
		int orig = num;

		while (num != 0) {
			int remainder = num % 10;
			result = result + Math.pow(remainder, 3);
			num = num / 10;
		}
		System.out.println(result);
		
		if((int)result == orig)
			return true;

		return false;
	}

}
