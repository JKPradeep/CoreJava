package java8Features.FunctionalInterfaces.ConsumerInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class ConsumerDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s = new Student("Pradeep", 95);
		
		Consumer<Student> c1 = i -> System.out.println(s.getName() + "111-");
		Consumer<Student> c2 = i -> System.out.println(s.getName() + "222-");	
		Consumer<Student> c3 = i -> System.out.println(s.getName() + "333-");
			
		c1.andThen(c2).andThen(c3).accept(s);


	}

}
