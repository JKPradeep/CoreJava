package collection;

import java.util.Comparator;
import java.util.TreeSet;

public class ComparatorDemo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e1 = new Employee(104, "Leela", 70000);
		Employee e2 = new Employee(102, "Pradeep", 50000);
		Employee e3 = new Employee(103, "Kais", 50000);
		Employee e4 = new Employee(101, "Jall", 60000);
		Employee e5 = new Employee(106, "Krishna", 10000);

		TreeSet t = new TreeSet(new MyComparator6());

		t.add(e1);
		t.add(e2);
		t.add(e3);
		t.add(e4);
		t.add(e5);

		System.out.println(t);

	}
}

class MyComparator6 implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {

		Employee e1 = (Employee) o1;

		Employee e2 = (Employee) o2;

		if (e2.getSalary() > e1.getSalary()) {
			return +1;
		} else if (e2.getSalary() < e1.getSalary()) {
			return -1;
		} else {
			return e1.getName().compareTo(e2.getName());
		}

	}

}
