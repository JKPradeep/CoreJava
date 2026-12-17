package java8Programs;

import java.util.Arrays;
import java.util.stream.Collectors;

//Reverse a String using Java8
public class ReverseStringJava8 {

	public static void main(String[] args) {

		String st = "KasiPradeep";

		// forLoop
		String ns = "";
		for (int i = st.length() - 1; i >= 0; i--) {
			ns = ns + st.charAt(i);
		}
		System.out.println(ns);

				// Use StringBuilder
		StringBuilder sb = new StringBuilder(st).reverse();
		System.out.println(sb);
		
		// Java8
		String name = "Kasi Pradeep"; 
		String reverse = Arrays.asList(name.split(" ")).stream().map(s -> new StringBuilder(s).reverse())
				.collect(Collectors.joining(" "));
		System.out.println(reverse);

		// Don't use - st.chars().mapToObj(c -> (char) c). for StringBuilder
		// Pass String t StringBuilder
	}
}
