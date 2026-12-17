package basics.PassByValueDemo13;

public class PassingRefObject {

	int a;

	public static void changeObjectReference(PassingRefObject refCopy) {
		System.out.println("Before value in changeObjectReference : " + refCopy.a);
		refCopy.a = 70;
		System.out.println("Updated value in changeObjectReference : " + refCopy.a);
	}

	public static void main(String[] args) {

		PassingRefObject refernce = new PassingRefObject();
		refernce.a = 40;
		System.out.println("Initial Value of a : " + refernce.a);
		changeObjectReference(refernce);
		System.out.println("Final Value of a : " + refernce.a);

	}

}
