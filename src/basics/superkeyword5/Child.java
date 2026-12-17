package basics.superkeyword5;

public class Child extends Parent {

	int a = 40;

	void display() {
		System.out.println("Display Child Method!!");
		System.out.println(a);
		System.out.println(super.a); // Immediate Parent Class Variables / Methods / Constructors
		super.display();
		
	}

	Child() {
//		super();
		System.out.println("Child Constr");
	}

	// super() //** Implicitly Executed by JVM **// - Constructor

	// We should use super keyword in Child Classes only

}
