package basics.constructorDemo3;
/**
 * 
 */

/**
 * @author kasi
 *
 */
public class ConstrrMain {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student std = new Student();     // Non Parameterized - default constructor
		System.out.println(std.rollNo); // int : 0 when value is not assigned
		System.out.println(std.name);  // String : null when value is not assigned

		Student std2 = new Student(23, "Pradeep"); // Parameterized
		System.out.println(std2.rollNo);
		System.out.println(std2.name);

	}

}
