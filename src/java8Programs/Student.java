package java8Programs;

import java.util.List;

public class Student {

	
	private int id;

	private List<String> names;

	private int salary;

	public Student(int id, List<String> names, int salary) {
		super();
		this.id = id;
		this.names = names;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<String> getNames() {
		return names;
	}

	public void setNames(List<String> names) {
		this.names = names;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", names=" + names + ", salary=" + salary + "]";
	}

}
