package java8Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Given a list of integers, find out all the numbers starting with 1 using Stream�functions?
public class Filter_Stream_2 {

	public static void main(String[] args) {

		List<Integer> lst = Arrays.asList(23, 154, 565, 1267, 88, 90, 987);

		lst.stream().filter(i -> (i + "").charAt(0) == '1').collect(Collectors.toList()).forEach(System.out::println);

		lst.stream().filter(i -> (i + "").startsWith("1")).collect(Collectors.toList()).forEach(System.out::println);
		
		System.out.println(
				List.of(23,  12, 56, 78, 67, 15).stream().map(i -> (i+"")).filter(s -> s.charAt(0)=='1').toList()
						);
	}

}
