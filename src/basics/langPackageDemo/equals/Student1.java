package basics.langPackageDemo.equals;

public class Student1 {

	int rollNo;
	String name;

	public Student1(int rollNo, String name) {
		super();
		this.rollNo = rollNo;
		this.name = name;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student1 s1 = new Student1(101, "Kasi");
		Student1 s2 = new Student1(101, "Teja");
		Student1 s3 = new Student1(101, "Kasi");
		Student1 s4 = s1;
		Student1 s5 = null;
		Student1 s6 = null;

		System.out.println(s1.equals(s2)); // false
		System.out.println(s1.equals(s3)); // false
		System.out.println(s1.equals(s4)); // true
		System.out.println(s1.equals(s5)); // false
		System.out.println(s1.equals("Satya")); // false
//		System.out.println(s6.equals(s5));  // NPE

		System.out.println("=-------------------=");

		// Don't use '==' for Objects equality, Not good Practice, 
		// Here we won't get NPE Properly
		System.out.println(s1 == s2); // false
		System.out.println(s1 == s3); // false
		System.out.println(s1 == s4); // true
		System.out.println(s1 == s5); // false
		System.out.println(s6 == s5); // true
	}
}
