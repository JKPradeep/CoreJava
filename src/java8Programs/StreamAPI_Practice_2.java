package java8Programs;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamAPI_Practice_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbrs = List.of(16, 3, 45, 4,  8,  12, 13, 6);
		
//		List<Integer> numbrs = List.of(16, 3, 45, 4,  8,  12, 13, 6, 4);

		List<Integer> evenNoList = numbrs.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println(evenNoList);

		Set<Integer> evenNoSet = numbrs.stream().filter(i -> i % 2 == 0).collect(Collectors.toSet());
		System.out.println(evenNoSet);

		Map<Integer, String> evenNoMap = numbrs.stream().filter(i -> i % 2 == 0)
				.collect(Collectors.toMap(Function.identity(), i -> String.valueOf(i)));
		System.out.println(evenNoMap);

		
//		Map<Integer, Integer> evenNoMapTest = numbrs.stream().filter(i -> i % 2 == 0)
//				.collect(Collectors.toMap(Function.identity(), i -> i));
//		System.out.println(evenNoMapTest);
	}

}
