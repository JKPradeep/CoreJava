package java8Features.TimeAPIDemo;

import java.time.Year;
import java.util.Scanner;

public class YearDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter No : ");
			int n = sc.nextInt();

			Year y = Year.of(n);

			if (y.isLeap()) {
				System.out.println(y + " is Leap Year");
			} else {
				System.out.println(y + " is not Leap Year");
			}
		}
	}

}
