package java8Features.FunctionalInterfaces.PredicateInterface;

import java.util.ArrayList;
import java.util.function.Predicate;


public class PredicateDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer[] integers = { 0, 5, 10, 15, 20, 25, 30, 35 };

		Predicate<Integer> pEven = p -> p % 2 == 0;

		Predicate<Integer> pGreater = p -> p > 10;

		for (Integer i : integers) {
			if (pEven.and(pGreater).test(i)) {
				System.out.println(i);
			}
		}
	}

}
