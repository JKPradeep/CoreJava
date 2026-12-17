package java8Programs;

import java.util.Arrays;
import java.util.List;

public class Reduce_Demo_ParallelStream {

	public static void main(String[] args) {

		// Find Product of All Nos
		List<Integer> nums = Arrays.asList(13, 2, 4, 5);

		int result = nums.parallelStream().reduce(1, (a, b) -> a * b, (p, q) -> p + q);

		System.out.println(result);  // No Clarity - reduce() --> Combiner
	}

}
