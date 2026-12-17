package collection;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetDemo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeSet<String> t = new TreeSet<String>();
		t.add("A");
		t.add("a");
		t.add("B");
		t.add("Z");
		t.add("L");
		t.add("Z");
		System.out.println(t);  // [A, B, L, Z, a]
		
		
		TreeSet<String> t2 = new TreeSet<String>(new MyComparator5());
		t2.add("A");
		t2.add("a");
		t2.add("B");
		t2.add("Z");
		t2.add("L");
		t2.add("Z");
		System.out.println(t2);  // [a, Z, L, B, A]

		
		Comparable c;   // Comparable(I) -- compareTo(T o) - DNSO
		Comparator cc;  // Comparator(I) -- compare(T o1, T o2) - Customized
		
	}

}
