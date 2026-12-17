package basics.Immutablility;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Teacher t1 = new Teacher(101, "Pradaep", "Javva");
		System.out.println(t1);
		
		t1 = new Teacher(101, "Pradaep", "Pyhtp");
		
		t1 = new Children(101, "Pradaep", "python","Buddi");
		System.out.println(t1);
		
		// We are change t1 - Failing Immutability, incase we extend the class
	}
}
