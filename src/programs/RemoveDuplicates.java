package programs;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> al = new ArrayList<Integer>();

		al.add(2);
		al.add(3);
		al.add(5);
		al.add(7);
		al.add(7);
		al.add(11);

		System.out.println(al);

		Set<Integer> NoDuplicatePrimes = new LinkedHashSet<Integer>(al);

		al.clear();

		al.addAll(NoDuplicatePrimes);

		System.out.println(al);

	}

}
