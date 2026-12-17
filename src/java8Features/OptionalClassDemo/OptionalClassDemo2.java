package java8Features.OptionalClassDemo;

import java.util.ArrayList;
import java.util.Optional;

public class OptionalClassDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> l = new ArrayList<Integer>();

//		l.add(10);
//		l.add(14);
//		l.add(3);
//		l.add(8);
//		l.add(12);
//		l.add(22);
//		l.add(23);

//		Optional<Integer> minO = l.stream().min((i1, i2) -> i1.compareTo(i2));
//		System.out.println("min in List with Optional " + minO);

		Integer min = l.stream().min((i1, i2) -> i1.compareTo(i2)).get();
		System.out.println("min in List with Optional " + min);
	}

}
