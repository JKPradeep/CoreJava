package java8Features.MapFlatMap;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MapDemo {

	public static void main(String[] args) {

		Student s1 = new Student(101, "Pradeep", 24);
		Student s2 = new Student(102, "Leela", 21);
		Student s3 = new Student(103, "Maaya", 41);

		List<Student> stds1 = new ArrayList<Student>();
		stds1.add(s1);
		stds1.add(s2);
		stds1.add(s3);
		School sc1 = new School("Vidya", stds1);

		Student s4 = new Student(201, "Ram", 64);
		Student s5 = new Student(202, "Teja", 51);
		Student s6 = new Student(303, "Jaya", 31);
		Student s7 = new Student(403, "Jala", 11);

		List<Student> stds2 = new ArrayList<Student>();
		stds2.add(s4);
		stds2.add(s5);
		stds2.add(s6);
		stds2.add(s7);
		School sc2 = new School("Rankers", stds2);

		List<School> schls = new ArrayList<School>();
		schls.add(sc2);
		schls.add(sc1);

		Board b = new Board(schls);

		System.out.println(b);

		// Map and FlatMap
		List<Stream<Integer>> A = b.getSchools().stream().map(sch -> sch.getStudents().stream().map(std -> std.getAge() + 2)).toList();
		System.out.println(A);  //incorrect

		List<Stream<Integer>> B = b.getSchools().stream().map(sch -> sch.getStudents().stream().map(std -> std.getAge() + 2)).collect(Collectors.toList());
		System.out.println(B);  // incorrect
		
		
		List<Integer> C = b.getSchools().stream().map(School :: getStudents).flatMap(Collection :: stream).map(s -> s.getAge() + 2).toList();
		System.out.println(C);  // Correct
	}

}
