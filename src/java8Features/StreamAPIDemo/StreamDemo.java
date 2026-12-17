package java8Features.StreamAPIDemo;

import java.util.stream.Stream;

public class StreamDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stream<Integer> s = Stream.of(10, 23, 33, 54, 65, 78);

		s.forEach(System.out::println);
	}

}
