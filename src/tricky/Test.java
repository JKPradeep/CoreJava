package tricky;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		List<Employee> empList = new ArrayList<>();
//		empList.add(new Employee(101,25000,"Leela","IT"));
//		empList.add(new Employee(102,35000,"Deepu","IT"));
//		empList.add(new Employee(103,25000,"aLeelaP","Mech"));
//		empList.add(new Employee(104,45000,"Mouni","Teacher"));
//		
//		List<Employee> newEmpList = empList.stream().sorted((e1,e2)-> e1.getSalary()<e2.getSalary() ? 1 : 
//			e1.getSalary()>e2.getSalary()?-1 :
//				e1.getName().compareToIgnoreCase(e2.getName())).toList();
//	
//		for(Employee e: newEmpList)
//		System.out.println(e.toString());
		
		FunctionInterfaceDemo fd = (() -> System.out.println("ello"));
		fd.show();
		
	
	}
}

class Employee {
	
	
	private Integer id;
	private Integer salary;
	private String name;
	private String dept;
	
	public Employee(Integer id, Integer salary, String name, String dept) {
		super();
		this.id = id;
		this.salary = salary;
		this.name = name;
		this.dept = dept;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", salary=" + salary + ", name=" + name + ", dept=" + dept + "]";
	}
	
	
	
}
