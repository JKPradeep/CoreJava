package practice;

import java.util.function.BiFunction;


public class BifuncDemo {

	public static void main(String[] args) {

		//multiply 2 nos using functional interface
				BiFunction<Integer, Integer, Integer> bif = ((a,b) -> a*b);
				System.out.println(bif.apply(2, 3));


	}

}
