package java8Features.MethodRefn.ConstructorRef;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// General : Here DemoClass Required
		Interf i1 = new DemoClass();           		// Upcasting : Can Assign Child Class Object to a Parent Class
		System.out.println(i1.getC(1, "Sample1"));
		System.out.println(i1.getC(2, "Sample2"));

		// Lambda Expression : No DemoClass Required, but we need to all attributes
		Interf i2 = (i, n) -> new Sample(i, n);
		System.out.println(i2.getC(11, "Sample11"));
		System.out.println(i2.getC(12, "Sample12")); // Initialised Constructor

		// Constructor Reference : No DemoClass Required
		// Interface getC() method refers Sample Class Constructor
		Interf i3 = Sample::new;
		System.out.println(i3.getC(111, "Sample111"));
		System.out.println(i3.getC(112, "Sample112")); // Initialised Constructor
	}

}
