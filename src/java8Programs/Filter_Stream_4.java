package java8Programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

//Find the Duplicates Elements in given IntegerList using Java8 Stream
public class Filter_Stream_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = Arrays.asList(3, 6, 5, 8, 9, 6, 8);

//		Set<Integer> s = new HashSet<Integer>(l);
//		System.out.println(s);

		Set<Integer> s = new HashSet<Integer>();

		List<Integer> ol = l.stream().filter(e -> !s.add(e)).toList();

		System.out.println(ol);

		
		// Another ways
		System.out.println(List.of(23, 45, 76, 45, 56, 6, 76, 45, 89).stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(i -> i.getValue() > 1).map(d -> d.getKey()).toList());
	}

}
