package basics.PassByValueDemo13;

public class PassByValuePrimitive {

	public static void changePrimitive(int aCopy) {
		System.out.println("Before value in changePrimitive : " + aCopy);
		aCopy = 70;
		System.out.println("Updated value in changePrimitive : " + aCopy);
	}

	public static void main(String[] args) {

		int a = 40;
		System.out.println("Initial Value of a : " + a);
		changePrimitive(a);
		System.out.println("Final Value of a : " + a);
	}

}
