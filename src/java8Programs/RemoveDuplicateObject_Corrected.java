package java8Programs;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RemoveDuplicateObject_Corrected {

	public static void main(String[] args) {

		Employeee e1 = new Employeee(101, "Kasi", "M", 32092);
		Employeee e2 = new Employeee(103, "Leela", "M", 7923);
		Employeee e3 = new Employeee(102, "Pradeep", "M", 6743);
		Employeee e4 = new Employeee(109, "Jalla", "M", 7923);
		Employeee e5 = new Employeee(106, "Krishna", "M", 12223);
		Employeee e6 = new Employeee(109, "Jalla", "M", 7923);
		Employeee e7 = new Employeee(102, "Pradeep", "M", 6743);

		List<Employeee> emps = new ArrayList<Employeee>();
		emps.add(e1);
		emps.add(e2);
		emps.add(e3);
		emps.add(e4);
		emps.add(e5);
		emps.add(e6);
		emps.add(e7);

		//System.out.println(emps);
				
		List<Employeee> demps = emps.stream().distinct().toList(); // Distinct refers to equals() method in that Class
		System.out.println(demps);

	}
}

//overriding equals and hashCode methods is essential when working with Java collections, 
//especially those that rely on hash-based algorithms for efficient retrieval and storage of objects. 
//It ensures that objects are properly compared and hashed, providing correct behavior in collections and 
//preventing unexpected behavior when dealing with duplicates.

class Employeee {

	private int id;;

	private String name;

	private String gender;

	private int salary;

	public Employeee(int id, String name, String gender, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public int hashCode() {
		return Objects.hash(gender, id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		
		System.out.println(getClass());
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employeee other = (Employeee) obj;
		return Objects.equals(gender, other.gender) && id == other.id && Objects.equals(name, other.name)
				&& salary == other.salary;
	}

	@Override
	public String toString() {
		return "Employeee [id=" + id + ", name=" + name + ", gender=" + gender + ", salary=" + salary + "]";
	}
	
	

}
