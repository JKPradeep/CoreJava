package java8Programs;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Count No. of Occurrences of words in String using Java 8x
public class Count_Word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "I am Kasi Pradeep Leela I like Leela I";

		System.out.println(
				Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));
		System.out.println(
				Stream.of(s.split(" ")).collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting())));

		// If I Need, Count of Each Character
		System.out.println(Arrays.stream(s.split("")).filter(l -> !l.equals(" "))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));
		System.out.println(Arrays.stream(s.split("")).filter(l -> !l.equals(" "))
				.collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting())));

		// Normal
//		int count = 0;
		Map<String, Integer> m = new HashMap<String, Integer>();
		String[] words = s.split(" ");

//		for (String w : words) {
//			if (m.containsKey(w)) {
//				count = count + 1;
//			} else {
//				count = 1;
//			}
//			m.put(w, count);
//		}

//		for (String w : words) {
//			if (m.containsKey(w)) {
//				m.put(w, m.get(w) + 1);
//			} else {
//				m.put(w, 1);
//			}
//		}

		for (String w : words) {
			m.put(w, m.getOrDefault(w, 0) + 1);
		}
		System.out.println(m);

		// Java8
		Set<String> uwords = new HashSet<String>(Arrays.asList(words));

		for (String w : uwords) {
			long c = Arrays.stream(words).filter(cw -> cw.equals(w)).count();
			System.out.println(w + " " + c);
		}

		// count function takes Long Values
	}

}
