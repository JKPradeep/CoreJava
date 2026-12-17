package java8Features.MethodRefn.ConstructorRef;

public class DemoClass implements Interf {

	public Sample getC(int id, String name) {

		Sample s = new Sample(id, name);
		return s;
	}

}
