package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class CollectionDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// All collectionFramework are java.util.* package
		Collection c;
		LinkedList ll;
		ArrayList alst;
		List lll;
		HashMap hm;

		Collections.sort(Arrays.asList(23, 45, 12));

		// Remove Duplicates
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(120);
		al.add(30);
		al.add(40);
		al.add(10);
		al.add(30);
		System.out.println(al); // [10, 120, 30, 40, 10, 30]

//		Remove Duplicate Elements
		Set<Integer> s = new HashSet<Integer>(al);
		System.out.println(s); // [120, 40, 10, 30]

//		Sorting Order of Elements
		Set<Integer> t = new TreeSet<Integer>(s);
		System.out.println(t); // [10, 30, 40, 120]

	}

}
