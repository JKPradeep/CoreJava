package java8Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Given a List of String, find the Strings whose length > 4 
public class Filter_Stream_5 {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("leela", "Kais", "Pradeep", "Krishna");

//		names.stream().filter(n -> n.length() > 4).collect(Collectors.toList()).forEach(System.out::println);

		names.stream().filter(n -> n.length()>4).forEach(System.out::println);
	}

}
