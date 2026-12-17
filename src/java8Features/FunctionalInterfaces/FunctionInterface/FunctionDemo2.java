/**
 * 
 */
package java8Features.FunctionalInterfaces.FunctionInterface;

import java.util.function.Function;

/**
 * @author jkpra
 *
 */
public class FunctionDemo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Function<Integer, Integer> f1 = i -> i * 2;
		Function<Integer, Integer> f2 = i -> i * i * i;
		

		System.out.println(f1.andThen(f2).apply(3)); // 3 * 2 => 6 ; 		6 * 6 * 6 => 216
		
		System.out.println(f1.compose(f2).apply(3)); // 3 * 3 * 3 => 27 ;   27 * 2 => 54
	}

}
