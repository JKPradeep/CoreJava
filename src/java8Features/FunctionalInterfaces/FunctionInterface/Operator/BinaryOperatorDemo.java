package java8Features.FunctionalInterfaces.FunctionInterface.Operator;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.IntBinaryOperator;

public class BinaryOperatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BiFunction<String, String, String> bf = (s1, s2) -> s1 + s2;
		System.out.println(bf.apply("Kasi", "Pradeep"));

		BinaryOperator<String> bo = (s1, s2) -> s1 + s2;
		System.out.println(bo.apply("Jalla", "Deepu"));
		
		IntBinaryOperator boi = (i1, i2) -> i1 * i2;
		System.out.println(boi.applyAsInt(5, 3));

	}

}
