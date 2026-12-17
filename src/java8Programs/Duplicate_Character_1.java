package java8Programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Duplicate_Character_1 {

	public static void main(String[] args) {

		String st = "KasiPradeep";

		System.out.println(st.indexOf('i') + " " + st.lastIndexOf('i'));

		// Find Duplicate Characters in the String
//		Set s = new HashSet();

//		st.chars().mapToObj(c -> (char) c).filter(ch -> !s.add(ch)).collect(Collectors.toList())
//				.forEach(System.out::println);

//		st.chars().mapToObj(c -> (char) c).filter(ch -> st.indexOf(ch) != st.lastIndexOf(ch))
//				.collect(Collectors.toSet()).forEach(System.out::println);

		// First Duplicate Character
//		st.chars().mapToObj(c -> (char) c).filter(ch -> st.indexOf(ch) != st.lastIndexOf(ch)).findFirst()
//				.ifPresent(System.out::println);

		List<Entry<String, Long>> chs = Arrays.stream(st.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(ent -> ent.getValue() > 1).collect(Collectors.toList());
		System.out.println(chs);

		System.out.println(
				Stream.of(st.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));

		System.out.println(
				Stream.of(st.split("")).collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting())));

		List<String> m = Stream.of(st.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(e -> e.getValue() > 1).map(k -> k.getKey()).toList();
		
//		System.out.println(Stream.of(st.split("")).filter(l -> st.indexOf(l) == st.lastIndexOf(l)).findFirst().get());

//		System.out.println(Stream.of(st.split("")).filter(l -> st.indexOf(l) == st.lastIndexOf(l))s.toList());
		
		System.out.println(Stream.of(st.split("")).filter(l -> st.indexOf(l) != st.lastIndexOf(l)).distinct().toList());
		
	}
}
