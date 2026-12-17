package java8Features.FunctionalInterfaces.FunctionInterface;

import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.IntToDoubleFunction;
import java.util.function.ToIntFunction;

public class PrimitiveFunctionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Function<Integer, Integer> f = a -> a*a;
		System.out.println(f.apply(6));
		
		// If already know   Input : Integer
		IntFunction<Integer> f1 =  a -> a*a;
		System.out.println(f1.apply(5));
		
		// If already know   Output : Integer
		ToIntFunction<Integer> f2 =  a -> a*a;
		System.out.println(f2.applyAsInt(7));
		
		ToIntFunction<String> f3 =  s -> s.length();
		System.out.println(f3.applyAsInt("Kasi"));
		
		IntToDoubleFunction f4 = s -> Math.sqrt(s);
		System.out.println(f4.applyAsDouble(3));
		
	}

}
