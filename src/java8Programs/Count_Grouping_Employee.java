package java8Programs;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Given an Employee class having Attribute ID, name, salary, gender, designation
//write a program to count no. of male and female employees in java8
public class Count_Grouping_Employee {

	public static void main(String[] args) {

		Employee e1 = new Employee(101, "Kasi", 32092, "Male", "TeamLead");
		Employee e2 = new Employee(103, "Leela", 7923, "Female", "Manager");
		Employee e3 = new Employee(102, "Pradeep", 6743, "Male", "TeamLead");
		Employee e4 = new Employee(109, "Jalla", 7923, "Male", "Developer");
		Employee e5 = new Employee(106, "Krishna", 12223, "Female", "Developer");

		List<Employee> emps = new ArrayList<Employee>();
		emps.add(e1);
		emps.add(e2);
		emps.add(e3);
		emps.add(e4);
		emps.add(e5);

		System.out.println(emps);

		long m = emps.stream().filter(e -> e.getGender() == "Male").count();
		System.out.println(m);

		long f = emps.stream().filter(e -> e.getGender() == "Female").count();
		System.out.println(f);

		// Single Line
		Map<String, Long> mp = emps.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		System.out.println(mp);

		//
		Map<String, Map<String, Long>> mpp = emps.stream().collect(Collectors.groupingBy(Employee::getDesignation,
				Collectors.groupingBy(Employee::getGender, Collectors.counting())));

		System.out.println(mpp);
		
		System.out.println(emps.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting())));
		
	}

}
