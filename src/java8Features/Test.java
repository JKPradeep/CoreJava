package java8Features;

import java.util.Arrays;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 21, 31, 40, 59, 60);
		numList.forEach(x -> {
			if (x % 2 == 0) {
				System.out.println("kas" + x);
				return;
			}
			System.out.println(x);
		});

	}

}
