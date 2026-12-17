package java8Features.FunctionalInterfaces.FunctionInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		>80  DISTINCTION - A
//		>65  FIRST CLASS - B
//		>55  SECOND CLASS- C
//		>35  THIRD CLASS - D
//		<=35  FAILED      - F

		Function<Student, String> f = s -> {
			int m = s.getMarks();
			return m > 80 ? "A" : m > 65 ? "B" : m > 55 ? "C" : m > 35 ? "D" : "F";
		};

		Predicate<Student> p = s -> s.getMarks() > 65;

		List<Student> students = new ArrayList<Student>();

		students.add(new Student("Pradeep", 95));
		students.add(new Student("Vijaya", 25));
		students.add(new Student("Teja", 86));
		students.add(new Student("Deepu", 56));
		students.add(new Student("Ram", 68));
		students.add(new Student("Jalla", 44));
		students.add(new Student("Kasi", 76));

		for (Student s : students) {
			if (p.test(s)) {
				System.out.println(s.getName() + " : " + s.getMarks() + " : " + f.apply(s));
			}
		}

	}

}
