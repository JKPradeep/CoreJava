package java8Features.StreamAPIDemo;

import java.util.ArrayList;
import java.util.stream.Stream;

public class CollectiontoArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> l = new ArrayList<Integer>();

		l.add(10);
		l.add(43);
		l.add(40);
		l.add(98);
		l.add(54);
		l.add(67);

		Integer[] arri = l.stream().toArray(Integer[]::new);

		for (Integer i1 : arri) {
			System.out.println(i1);
		}

		System.out.println("== Stream on Arrays==");
		Stream.of(arri).forEach(System.out::println);
	}

}
