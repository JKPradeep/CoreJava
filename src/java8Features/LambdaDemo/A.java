package java8Features.LambdaDemo;

public class A  {

	public static void main(String[] args) {

		AI ai = () -> {
			System.out.println("Showing !!!");
		};
		ai.show();
	}
}
