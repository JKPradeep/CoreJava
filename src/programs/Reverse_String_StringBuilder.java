package programs;

import java.util.Arrays;
import java.util.stream.Collectors;

// Palindrome  string = stringreverse 
public class Reverse_String_StringBuilder {

	public static void main(String[] args) {

		String s = "pradarpe";

		// StringBuilder
		String rs = new StringBuilder(s).reverse().toString();
		
		System.out.println(s);
		System.out.println(rs);
		
		if(s.equalsIgnoreCase(rs))
			System.out.println("Palindrome");
		else
			System.out.println("Not Palindrome");

	}

}
