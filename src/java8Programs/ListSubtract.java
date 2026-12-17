package java8Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

// List1 - List2 => LeftJoin
public class ListSubtract {

	public static void main(String[] args) {

		List<Integer> listA = new ArrayList<>();

		listA.add(34);
		listA.add(32);
		listA.add(67);
		listA.add(6);
		listA.add(12);
		listA.add(90);

		System.out.println(listA);

		List<Integer> listB = new ArrayList<>();

		listB.add(39);
		listB.add(32);
		listB.add(267);
		listB.add(6);
		listB.add(12);
		listB.add(790);
		
//		List<Integer> listB = Arrays.asList(39, 32, 267, 6, 12, 790);

		System.out.println(listB);

		listA.removeAll(listB);
		System.out.println(listA); // 34, 67, 90

		// JAVA-8
		System.out.println(listA.stream().filter(i -> ! listB.contains(i)).collect(Collectors.toList()));
		
	}
}
