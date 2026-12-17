package collectionUtility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import java8Features.LambdaExpressionDemo.ComparatorEmployee.Employee;

public class ComparatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> emps = new ArrayList<Employee>();
		emps.add(new Employee(161, "Kasi"));
		emps.add(new Employee(101, "Pradeep"));
		emps.add(new Employee(131, "Jalla"));
		emps.add(new Employee(141, "Satya"));
		emps.add(new Employee(100, "Jalla"));

		System.out.println(emps);
		
		Comparator<Employee> c = (e1, e2) -> (e1.getId() < e2.getId()) ? -1 : (e1.getId() > e2.getId()) ? 1 : 0;
		Collections.sort(emps, c);
		System.out.println(emps);
	}

}
