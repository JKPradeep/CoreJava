package basics.langPackageDemo.getClassDemo;

import java.lang.reflect.Method;

public class ObjectClassMethods {

	public static void main(String[] args) throws ClassNotFoundException {
		// TODO Auto-generated method stub

		Class c = Class.forName("java.lang.Object");

		Method[] m = c.getDeclaredMethods();

		int count = 0; 
		for (Method m1 : m) {
			System.out.println(m1);
			count++;
		}
		System.out.println("No. of Methods in Object Class " + count);
		
	}

}
