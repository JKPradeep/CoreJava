package java8Features.FunctionalInterfaces.FunctionInterface.Operator;

import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.UnaryOperator;

public class UnaryOperatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<Integer, Integer> f = a -> a * a;
		System.out.println(f.apply(3));

		UnaryOperator<Integer> f1 = a -> a * a;
		System.out.println(f1.apply(4));

		IntUnaryOperator f2 = a -> a * a;
		System.out.println(f2.applyAsInt(5));

		IntUnaryOperator f3 = a -> a + 3;
		System.out.println(f2.andThen(f3).applyAsInt(5));

	}

}
