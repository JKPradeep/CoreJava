package java8Features.MethodRefn;

interface Interf {

	void add(int a, int b); // interface consists only One Abstract Method called as FunctionalInterface =>
							// Can apply lambda Expression
}

public class MethodRefDemo1 {

	public static void sum(int x, int y) {
		System.out.println("Sum : " + (x + y));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Interf i = (a, b) -> System.out.println("Sum : " + (a + b));// Lambda Expression -
																	// Ignore - AccessModifier,returnType.
																	// Consider Only Arguments and Logic
		i.add(4, 5); // Method in Interface and its arguments

		
		
		// Method Reference : Alternative to Lambda Expression
		// Method Reference for Code reusualibity.
		// Method Reference applied when its implementation already present
		// :: operator is used
		// Functional Interface add() method refers to sum() method in MethodRefDemo1
		// Consider only Arguments Type should be same for sum(int,int) & add(int,int)
		// Can differs AccessModifier, returnType, static / instance
		// If method is not Static, Need to Create Object for MethodRefDemo1.sum()
		Interf i1 = MethodRefDemo1::sum;
		i1.add(2, 6);
	}

}
