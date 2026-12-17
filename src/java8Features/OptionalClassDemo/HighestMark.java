package java8Features.OptionalClassDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HighestMark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Student> students = new ArrayList<Student>();

		students.add(new Student(1001, "Kasi", 79));
		students.add(new Student(1002, "Pradeep", 78));
		students.add(new Student(1003, "JallaJJJJ", 67));
		students.add(new Student(1004, "Deepu", 74));

		Student s = students.stream().max((s1, s2) -> (s1.getName().compareTo(s2.getName()))).get();
		
//		Student s11 = students.stream().filter( i -> i.getMarks()>80).findFirst().get();
		
		Optional<Student> s1 = students.stream().filter( i -> i.getMarks()>80).findFirst();

		if(! s1.isEmpty())
			System.out.println(s1.get().getMarks());
		
		System.out.println(s);
		System.out.println(s1);
		
		
		// orElse
	}

}
