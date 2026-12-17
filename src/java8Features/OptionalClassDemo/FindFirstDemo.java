package java8Features.OptionalClassDemo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> lst = Arrays.asList("A", "B", "C", "D");

		Optional<String> b = lst.stream().filter(i -> i.equalsIgnoreCase("B")).findFirst();

		System.out.println(b);

		System.out.println(b.get());

		System.out.println(b.isPresent());

		System.out.println(b.isEmpty());

		b.ifPresentOrElse(value -> System.out.println("Found: " + value), () -> System.out.println("Not found"));

	}
}
