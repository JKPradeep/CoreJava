package java8Programs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Given an Employee class having Attribute ID, name, salary, 
// Write a program to store employee objects in map so that no two duplicate employees should be stored�in�the�map
public class RemoveDuplicateObject {

	public static void main(String[] args) {

		Employee e1 = new Employee(101, "Kasi", 32092);
		Employee e2 = new Employee(103, "Leela", 7923);
		Employee e3 = new Employee(102, "Pradeep", 6743);
		Employee e4 = new Employee(109, "Jalla", 7923);
		Employee e5 = new Employee(106, "Krishna", 12223);
		Employee e6 = new Employee(109, "Jalla", 7923);
		Employee e7 = new Employee(102, "Pradeep", 6743);

		List<Employee> emps = new ArrayList<Employee>();
		emps.add(e1);
		emps.add(e2);
		emps.add(e3);
		emps.add(e4);
		emps.add(e5);
		emps.add(e6);
		emps.add(e7);

		System.out.println(emps);

		Map<Integer, Employee> m = new HashMap<Integer, Employee>();

		for (Employee e : emps) {
			m.put(e.getId(), e);
		}

		System.out.println(m);
	}
}
