package java8Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Given a list of integers, find the total number of elements present in the list using Stream�functions?
public class Count_Filter {

	public static void main(String[] args) {

		int[] integers = new int[] { 2, 4, 5, 7, 9 };
//		int[] integers =  { 2, 4, 5, 7, 9 };  // Alternative way Assigning

		// long c = Stream.of(integers).count(); -- Not Correct
		// long c = Arrays.asList(integers).stream().count(); -- Not Correct

		long c = Arrays.stream(integers).count();
		System.out.println(c);

		// To Convert Array to List
		List<Integer> integerList = new ArrayList<>(Arrays.asList(Arrays.stream(integers).boxed().toArray(Integer[]::new)));

		
	}
}
