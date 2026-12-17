package java8Features.FunctionalInterfaces.PredicateInterface;

import java.util.ArrayList;
import java.util.function.Predicate;


public class PredicateDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Employee> employees = new ArrayList<Employee>();

		employees.add(new Employee("Kasi", 98200.25));
		employees.add(new Employee("Pradeep", 18200.25));
		employees.add(new Employee("Deepu", 45200));

		Predicate<Employee> p = e -> e.getSalary() > 20000;

		for (Employee employee : employees) {
			if (p.test(employee)) {
				System.out.println(employee.getName() + " " + employee.getSalary());
			}
		}
	}

}
