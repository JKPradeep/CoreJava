package java8Programs;

import java.util.Arrays;
import java.util.List;

public class FlatMap_CityDemo {

	public static void main(String[] args) {

		List<String> a = List.of("Chennai", "Bangalore", "Mangalore", "Mumbai");

		List<String> b = List.of("Noida", "Coimbatore", "Hyderabad");

		List<List<String>> c = List.of(a, b);
		
		System.out.println(c.stream().flatMap(List::stream).map(city -> city + " City")
				.filter(cityName -> cityName.startsWith("C")).toList());

		System.out.println(c.stream().flatMap(List::stream).map(city -> city.split("")).flatMap(Arrays::stream)
				.map(l -> l.toLowerCase()).distinct().sorted().toList());
		
//		  List<String> fruitsPerson1 = Arrays.asList("Apple", "Banana", "Orange");
//        List<String> fruitsPerson2 = Arrays.asList("Grapes", "Kiwi", "Mango");
//        List<String> fruitsPerson3 = Arrays.asList("Strawberry", "Pineapple", "Cherry");
//
//        List<List<String>> fruitsLists = Arrays.asList(fruitsPerson1, fruitsPerson2, fruitsPerson3);
		
		

	}
}