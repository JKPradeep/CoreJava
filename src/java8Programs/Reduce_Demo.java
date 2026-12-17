package java8Programs;

import java.util.Arrays;
import java.util.List;

public class Reduce_Demo {

	public static void main(String[] args) {

		// Find Product of All Nos
		List<Integer> nums = Arrays.asList(12, 2, 4, 5);

		int result = nums.stream().reduce(1, (a,b)-> a*b);
		
		System.out.println(result);
	}

}
