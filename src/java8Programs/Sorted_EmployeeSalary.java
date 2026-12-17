package java8Programs;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Given an Employee class having Attribute ID, name, salary, 
// write a program to sort employee object using salary in Descending Order! If salary is same sort it�using�the�name in Ascending Order
public class Sorted_EmployeeSalary {

	public static void main(String[] args) {

		Employee e1 = new Employee(101, "Kasi", 32092);
		Employee e2 = new Employee(103, "Leela", 7923);
		Employee e3 = new Employee(102, "Pradeep", 6743);
		Employee e4 = new Employee(109, "Jalla", 7923);
		Employee e5 = new Employee(106, "Krishna", 12223);
		Integer a = 10;
		Integer b = 20;

		List<Employee> emps = new ArrayList<Employee>();
		emps.add(e1);
		emps.add(e2);
		emps.add(e3);
		emps.add(e4);
		emps.add(e5);

		System.out.println(emps);

		List<Employee> empsorted = emps.stream()
				.sorted((o1, o2) -> o1.getSalary() < o2.getSalary() ? +1
						: o1.getSalary() > o2.getSalary() ? -1 : o1.getName().compareTo(o2.getName()))
				.collect(Collectors.toList());


		System.out.println(empsorted);
		
	}
}
