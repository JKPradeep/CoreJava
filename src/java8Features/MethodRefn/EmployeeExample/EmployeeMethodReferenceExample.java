package java8Features.MethodRefn.EmployeeExample;

import java.util.Arrays;
import java.util.List;

public class EmployeeMethodReferenceExample {
	public static void main(String[] args) {
		// Creating a list of employees
		List<Employee> employees = Arrays.asList(new Employee("John", 1), new Employee("Alice", 2),
				new Employee("Bob", 3));

//		 Using method references to get and print employee names
//		 employees.stream().map(Employee::getName).forEach(System.out::println);

//		 Alternatively, using lambda expression
//		 employees.stream().map(employee -> employee.getName()).forEach(System.out::println);

		// Using method reference to call the setName method
		employees.forEach(EmployeeMethodReferenceExample::setNameToUpperCase);

		// Print updated names
		employees.forEach(employee -> System.out.println("Updated Name: " + employee.getName()));
	}

	// Method reference to call the setName method and set the name to uppercase
	private static void setNameToUpperCase(Employee employee) {
		employee.setName(employee.getName().toUpperCase());
	}
}

class Employee {
	private String name;
	private int id;

	public Employee(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
}
