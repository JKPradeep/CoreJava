package java8Programs;

import java.util.Arrays;

//Given a String, find the first non-repeated character in it using Stream�functions?
//Given a String, find the first repeated character in it using Stream�functions
public class Duplicate_Character_2 {

	public static void main(String[] args) {

		String s = "pradeep";
		System.out.println(s.indexOf('p') + " " + s.lastIndexOf('p'));

		// First NonRepeated character
//		s.chars().mapToObj(c -> (char) c).filter(c -> s.indexOf(c) == s.lastIndexOf(c)).findFirst()
//				.ifPresent(System.out::println);

		// First Repeated character
//		s.chars().mapToObj(c -> (char) c).filter(c -> s.indexOf(c) != s.lastIndexOf(c)).findFirst()
//				.ifPresent(System.out::println);

		// s.chars() -> IntStream

		System.out.println(
				Arrays.stream(s.split("")).filter(e -> s.indexOf(e) == s.lastIndexOf(e)).findFirst().get());

		System.out.println(
				Arrays.stream(s.split("")).filter(e -> s.indexOf(e) != s.lastIndexOf(e)).findFirst().get());
	}
}
