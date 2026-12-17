package java8Features.FunctionalInterfaces.PredicateInterface;

import java.util.function.Predicate;

public class PredicateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] names = { "Ram", "Vijaya", "Teja", "Deepu", "Pradeep", "Leela" };

		Predicate<String> p = s -> s.length() > 4;

		for (String n : names) {
			if (p.test(n)) {
				System.out.println(n);
			}
		}
	}
}
