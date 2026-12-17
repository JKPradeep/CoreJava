package java8Features.FunctionalInterfaces.PredicateInterface;

import java.util.function.BiPredicate;

public class BiPredicateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BiPredicate<Integer, Integer> bp = (x, y) -> (x + y) % 2 == 0;
		
		System.out.println(bp.test(3, 4));
		System.out.println(bp.test(30, 40));

	}

}
