package java8Programs;

import java.util.function.BiFunction;

// Multiply 2 Nos using Functional Interface
public class BiFunctionalInterfaceDemo {

	public static void main(String[] args) {

		BiFunction<Integer, Integer, Integer> biObj = (a, b) -> a * b;

		System.out.println(biObj.apply(4, 5));

	}

}
