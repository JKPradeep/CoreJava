package practice;

import java.util.Objects;

public class Employee {

    private Integer id;
    private String name;
    private Integer Salary;
    private String gender;
    private String designaion;

   

    public Employee(Integer id, String name, Integer salary, String gender, String designaion) {
		//super();
		this.id = id;
		this.name = name;
		Salary = salary;
		this.gender = gender;
		this.designaion = designaion;
	}

	public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getDesignaion() {
        return designaion;
    }

    public void setDesignaion(String designaion) {
        this.designaion = designaion;
    }

    public Integer getSalary() {
        return Salary;
    }

    public void setSalary(Integer salary) {
        Salary = salary;
    }

    // Ensure that equals() is case-insensitive for 'gender' and checks all fields
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return Objects.equals(id, employee.id) &&
               Objects.equals(name, employee.name) &&
               Objects.equals(Salary, employee.Salary) &&
               gender.equalsIgnoreCase(employee.gender) &&  // Case-insensitive gender comparison
               Objects.equals(designaion, employee.designaion);
    }

    // Override hashCode to ensure that case-insensitivity of gender is taken into account
    @Override
    public int hashCode() {
        return Objects.hash(id, name, Salary, gender.toLowerCase(), designaion);  // Case-insensitive hash code for gender
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + Salary + ", gender='" + gender + "', designaion='" + designaion + "'}";
    }
}
