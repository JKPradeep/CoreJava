package java8Features.StreamAPIDemo;

import java.util.Arrays;

public class ArrayStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] arr = { "a", "e", "i", "o", "u" };

		Arrays.stream(arr).forEach(i -> System.out.println(i));

		System.out.println("***************");

		Arrays.stream(arr, 2, 4).forEach(i -> System.out.println(i));    // index from 2(Inclusive) to 4(Exclusive)
		
	}

}
