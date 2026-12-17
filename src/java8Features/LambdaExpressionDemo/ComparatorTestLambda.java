package java8Features.LambdaExpressionDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ComparatorTestLambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = new ArrayList<Integer>();

		l.add(95);
		l.add(56);
		l.add(20);
		l.add(104);
		l.add(63);
		l.add(44);
		l.add(560);

		System.out.println(l);

//		MyComparator5 c = new MyComparator5();      // General : Using MyComparator5 Class. For Lambda, MyComparator5 Class is not required
//		Collections.sort(l, c);

		Comparator<Integer> c = (o1, o2) -> (o1 < o2) ? -1 : (o1 > o2) ? 1 : 0;
		Collections.sort(l, c);

		System.out.println(l);

		l.stream().forEach(System.out::println);

		List<Integer> l2 = l.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println(l2);

	}

}
