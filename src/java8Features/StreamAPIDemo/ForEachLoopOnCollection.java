package java8Features.StreamAPIDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ForEachLoopOnCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = new ArrayList<Integer>();

		for (int i = 1; i < 11; i++) {
			l.add(i);
		}

		System.out.println(l);

		System.out.println("===Applying forEach on List Normally===");
		for (int i : l)
			System.out.println(i);

		System.out.println("===Applying forEach on List Directly===");
		l.forEach(i -> System.out.println(i));

		System.out.println("===Applying forEach on List using Consumer===");
		Consumer<Integer> c = i -> System.out.println(i);
		l.stream().forEach(c);

		System.out.println("===Applying forEach on List using Consumer directly===");
		l.stream().forEach(i -> System.out.println(i));

		System.out.println("===Applying forEach on List using MethodRef");
		l.stream().forEach(System.out::println);

	}
}
