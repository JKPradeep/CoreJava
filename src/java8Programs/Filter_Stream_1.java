package java8Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Given a list of integers, find out all the even numbers exist in the list using Stream�functions 
public class Filter_Stream_1 {

	public static void main(String[] args) {

		List<Integer> lst = Arrays.asList(23, 54, 565, 67, 88, 90, 987);

		lst.stream().filter(e -> e % 2 == 0).collect(Collectors.toList()).forEach(System.out::println);

		
//		List.of(23,  12, 56, 78, 67).stream().filter(e -> e%2==0).toList();
	}

}
