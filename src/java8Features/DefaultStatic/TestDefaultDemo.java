package java8Features.DefaultStatic;

public class TestDefaultDemo implements Left, Right{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestDefaultDemo t = new TestDefaultDemo();
		t.m1();
	}


	@Override
	public void m1() {
		// Implementation
//		Right.super.m1();
	}

}
