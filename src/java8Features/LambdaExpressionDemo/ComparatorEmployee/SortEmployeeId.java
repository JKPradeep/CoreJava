package java8Features.LambdaExpressionDemo.ComparatorEmployee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortEmployeeId {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> emps = new ArrayList<Employee>();
		emps.add(new Employee(161, "Kasi"));
		emps.add(new Employee(101, "Pradeep"));
		emps.add(new Employee(131, "Jalla"));
		emps.add(new Employee(141, "Satya"));
		emps.add(new Employee(100, "Jalla"));

		System.out.println(emps);

		// Sort in Ascending Order based on Employee Id
		Comparator<Employee> c = (e1, e2) -> (e1.getId() < e2.getId()) ? -1 : (e1.getId() > e2.getId()) ? 1 : 0;
		Collections.sort(emps, c);
		System.out.println(emps);

		// Sort in Ascending Order based on Employee Names Alphabetical order - Comparable ??
		Comparator<Employee> c1 = (e1, e2) -> (e1.getName()).compareTo(e2.getName());
		Collections.sort(emps, c1);
		System.out.println(emps);

	}

}
