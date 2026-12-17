package basics.instanceofDemo12;

public class TestMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Dog d = new Dog();

		System.out.println(d instanceof Animal);
		System.out.println(d instanceof Dog);

		Animal a = new Dog(); // upcasting
		System.out.println(a); // DogC@68837a77

		Dog d1 = (Dog) a; // downcasting
		System.out.println(d1); // DogC@68837a77

	}

}
