package tricky.Question1.Inheritance;

public class Child extends Parent {

	public void show() {              // If use private, this would cause an error
		System.out.println("Child Show");
		super.show();
	}
	
	public static void display() {
		System.out.println("child display");
	}

}


