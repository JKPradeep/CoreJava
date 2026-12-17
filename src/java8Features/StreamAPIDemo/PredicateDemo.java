package java8Features.StreamAPIDemo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = Arrays.asList(15, 10, 13, 14, 17, 18, 20);

		// l.stream().filter(i -> i%2==0).forEach(System.out :: println);

		Predicate<Integer> isEven = (i) -> i % 2 == 0;

		l.stream().filter(isEven).forEach(System.out::println);

	}

}
