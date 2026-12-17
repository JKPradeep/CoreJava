package java8Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Given a list of integers, find the maximum value element present in it using Stream functions?
public class Sorted_Integer {

	public static void main(String[] args) {

		List<Integer> lst = Arrays.asList(23, 154, 565, 1267, 88, 90, 987);

		List<Integer> slst = lst.stream().sorted((n,o) -> n>o ? -1 : n<o ? 1 : 0).collect(Collectors.toList());
		System.out.println(slst);
		
//		lst.stream().sorted((a, b) -> -a.compareTo(b)).findFirst().ifPresent(System.out::println);

		System.out.println(lst.stream().max((a, b) -> a.compareTo(b)).get());
	}

}
