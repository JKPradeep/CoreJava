package programs;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharsCountDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Output : {P=1, p=1, a=1, r=1, d=1, e=2}

		String s = "Pradeep";

//		char[] carray = s.toCharArray();
//
//		Map<Character, Integer> charMap = new HashMap<Character, Integer>();
//
//		for (char c : carray) {
//			if (charMap.containsKey(c)) {
//				charMap.put(c, charMap.get(c) + 1);
//			} else {
//				charMap.put(c, 1);
//			}
//		}
//
//		System.out.println(charMap);
		
		System.out.println(Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
	}
}
