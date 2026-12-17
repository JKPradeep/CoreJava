package basics.langPackageDemo.getClassDemo;

import java.lang.reflect.Method;

public class getClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "kasi";

		Class c = s.getClass();

		System.out.println("FULLY QUALIFIED CLASS NAME " + c.getName());

		Method[] m = c.getDeclaredMethods();

		int count = 0;
		for (Method mm : m) {
			System.out.println(mm.getName());
			count++;
		}
		System.out.println(count);
	}

}
