package java8Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Difference between skip(n) and limit(n) 
public class Skip_Limit {

	public static void main(String[] args) {

		List<Integer> l = Arrays.asList(45, 67, 87, 23, 12, 89);
		
		System.out.println(l.stream().skip(2).collect(Collectors.toList())); // [87, 23, 12, 89] - Discards First N elements
		
		System.out.println(l.stream().limit(3).collect(Collectors.toList())); // [45, 67, 87]    - Returns First N elements
		
		// skip, limit function takes long Values
		
	}

}
