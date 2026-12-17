/**
 * 
 */
package java8Features.FunctionalInterfaces.FunctionInterface;

import java.util.function.Function;

/**
 * @author jkpra
 *
 */
public class FunctionDemo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Function<Integer, Integer> f = i -> i * i;

		System.out.println(f.apply(4));       // 16
		System.out.println(f.apply(5));       // 25
		
		
		Function<String, Integer> f2 = s -> s.length();
		System.out.println(f2.apply("Kasi"));  // 4
	}

}
