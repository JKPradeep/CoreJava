package java8Features.FunctionalInterfaces.PredicateInterface;

import java.util.function.IntPredicate;
import java.util.function.Predicate;

public class PrimitivePredicateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] x = { 0, 5, 10, 15, 20, 24, 25, 30 };

		Predicate<Integer> p = a -> a % 2 == 0;

		for (int i : x) {
			if (p.test(i)) {
				System.out.println(i);
			}
		}

		System.out.println("----------");

		IntPredicate ip = a -> a % 2 == 0;

		for (int i : x) {
			if (ip.test(i)) {
				System.out.println(i);
			}
		}

	}

}
