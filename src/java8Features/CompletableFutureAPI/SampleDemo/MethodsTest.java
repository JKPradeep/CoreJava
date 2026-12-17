package java8Features.CompletableFutureAPI.SampleDemo;

import java.util.ArrayList;
import java.util.List;

public class MethodsTest {

	public List<Integer> m1() {

		List<Integer> l = new ArrayList<Integer>();

		for (int i = 0; i < 100; i++) {
			l.add(i);
			System.out.println(i);
		}
		return l;
	}

	public List<Integer> m2() {

		List<Integer> m = new ArrayList<Integer>();

		for (int i = 5000; i < 5100; i++) {
			m.add(i);
			System.out.println(i);
		}
		return m;
	}

}
