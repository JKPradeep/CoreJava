package java8Programs;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamAPI_Practice_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> l = new ArrayList<Integer>();

		l.add(10);
		l.add(14);
		l.add(3);
		l.add(8);
		l.add(12);
		l.add(22);
		l.add(23);

		// List
		System.out.println("List " + l);

		// EvenNoList
		List<Integer> evenList = l.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println("EvenNoList " + evenList);

		// EvenNoList in Sorted Order - Ascending
		List<Integer> evenSortAList = l.stream().filter(i -> i % 2 == 0).sorted().collect(Collectors.toList());
		System.out.println("EvenNoList in Sorted Order - Ascending " + evenSortAList);

		// EvenNoList in Sorted Order - Descending
		List<Integer> evenSortDList = l.stream().filter(i -> i % 2 == 0)
				.sorted((i1, i2) -> (i1 < i2) ? 1 : (i1 > i2) ? -1 : 0).collect(Collectors.toList());
		System.out.println("EvenNoList in Sorted Order - Descending " + evenSortDList);

		// EvenNoList in Sorted Order - Ascending using compareTo
		List<Integer> evenSortACList = l.stream().filter(i -> i % 2 == 0).sorted((i1, i2) -> i1.compareTo(i2))
				.collect(Collectors.toList());
		System.out.println("EvenNoList in Sorted Order - Ascending using compareTo " + evenSortACList);

		// EvenNoList in Sorted Order - Descending using compareTo
		List<Integer> evenSortDCList = l.stream().filter(i -> i % 2 == 0).sorted((i1, i2) -> -i1.compareTo(i2))
				.collect(Collectors.toList());
		System.out.println("EvenNoList in Sorted Order - Descending using compareTo " + evenSortDCList);

		// min in List with Optional - DNSO - Ascending
		Optional<Integer> minO = l.stream().min((i1, i2) -> i1.compareTo(i2));
		System.out.println("min in List with Optional " + minO);

		// min in List - DNSO - Ascending
		Integer min = l.stream().min((i1, i2) -> i1.compareTo(i2)).get();
		System.out.println("min in List " + min);

		// max in List - DNSO - Ascending
		Integer max = l.stream().max((i1, i2) -> i1.compareTo(i2)).get();
		System.out.println("min in List " + max);

		// Count EvenNo in List
		long totalNoOfEvenNo = l.stream().filter(i -> i % 2 == 0).count();
		System.out.println("Count EvenNo in List " + totalNoOfEvenNo);

		// Add 5 to EveryElement in List
		List<Integer> addFiveList = l.stream().map(i -> i + 5).collect(Collectors.toList());
		System.out.println("Add 5 to EveryElement in List " + addFiveList);

	}

}
