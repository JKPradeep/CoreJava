package java8Features.FunctionalInterfaces.FunctionInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class BiFunctionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Student> students = new ArrayList<Student>();

		BiFunction<String, Integer, Student> bf = (n, m) -> new Student(n, m);

		students.add(bf.apply("Kasi", 90));
		students.add(bf.apply("Deepu", 60));
		students.add(bf.apply("Jalla", 80));

		for (Student s : students) {
			System.out.println(s.getName() + " : " + s.getMarks());
		}

	}

}
