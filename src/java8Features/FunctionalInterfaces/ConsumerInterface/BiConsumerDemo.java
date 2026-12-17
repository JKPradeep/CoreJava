package java8Features.FunctionalInterfaces.ConsumerInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

import java8Features.FunctionalInterfaces.FunctionInterface.Student;

public class BiConsumerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Add Grace Marks +5

		List<Student> students = new ArrayList<Student>();
		students.add(new Student("Kasi", 90));
		students.add(new Student("Deepu", 60));
		students.add(new Student("Jalla", 80));

		BiConsumer<Student, Integer> bc = (s, g) -> s.setMarks(s.getMarks() + g);

		for (Student s : students) {
			bc.accept(s, 5);
		}

		for (Student s : students) {
			System.out.println(s.getName() + " : " + s.getMarks());
		}
	}

}
