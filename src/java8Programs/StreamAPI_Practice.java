package java8Programs;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class StreamAPI_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = new ArrayList<Integer>();

		l.add(2);
		l.add(3);
		l.add(4);
		l.add(5);
		l.add(6);
		l.add(7);

		// Predicate - filter()
		List<Integer> evenInteger = l.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println(evenInteger);

		// Function - apply()
		List<Integer> squaringInteger = l.stream().map(i -> i * i).collect(Collectors.toList());
		System.out.println(squaringInteger);

		// Consumer - accept()
		l.forEach(System.out::println);

		// Supplier - get()
		Supplier<Date> s = () -> new Date();
		System.out.println(s.get());

	}

}
