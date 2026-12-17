package java8Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Map_Flatmap_Demo2 {

	public static void main(String[] args) {

		Student s1 = new Student(101, Arrays.asList("Kasi", "Pradeep"), 932092);
		Student s2 = new Student(102, Arrays.asList("Jalla", "Pradeep"), 332092);
		Student s3 = new Student(103, Arrays.asList("Leela", "Kasi"), 320392);

		List<Student> stds = new ArrayList<Student>();
		stds.add(s1);
		stds.add(s2);
		stds.add(s3);

		System.out.println(stds);

		List<String> names = stds.stream().map(Student::getNames).flatMap(Collection::stream).distinct()
				.collect(Collectors.toList());

		System.out.println(names);

//		----------------

		Map<Integer, List<String>> m = new HashMap<>();
		m.put(s1.getId(), s1.getNames());
		m.put(s2.getId(), s2.getNames());
		m.put(s3.getId(), s3.getNames());

		List<String> names1 = m.values().stream().flatMap(Collection::stream).distinct().collect(Collectors.toList());
		System.out.println(names1);

		List<String> names2 = m.values().stream().flatMap(List::stream).distinct().collect(Collectors.toList());
		System.out.println(names2);

	}

}
