package programs;

import java.util.Scanner;

public class FibonacciDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Fibonacci : 0 1 1 2 3 5 8 11 ...
		
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Count of Series Count : ");
		int n = sc.nextInt();
		
		System.out.print("Enter 1st value in series: ");
		int a = sc.nextInt();

		System.out.print("Enter 2n3d value in series:  ");
		int b = sc.nextInt();

		// 4 5 .... 9 14 ...
		if(n>2)
			for (int i = 1; i <= n-2; i++) {

				int c = a + b;
				System.out.println(c);

				a = b;
				b = c;
			}
	}

}
