package programs;

// Swapping without 3rd variable
public class SwappingWithoutThird {

	public static void main(String[] args) {

		int a = 9;

		int b = 11;

		a = a + b;
		b = a - b;  // a+b -b = b
		a = a - b;  // a+(a-b) - (a-b) = a

		System.out.println("a " + a);
		System.out.println("b " + b);

	}

}
