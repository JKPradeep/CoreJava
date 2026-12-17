package basics.langPackageDemo.equals;

import java.util.Objects;

public class Student2 {

	int rollNo;
	String name;

	public Student2(int rollNo, String name) {
		super();
		this.rollNo = rollNo;
		this.name = name;
	}

	// s1.equals(s2)
	// Overriding equals() method for content Comparison only

//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		Student2 other = (Student2) obj;
//		return Objects.equals(name, other.name) && rollNo == other.rollNo;
//	}

	public boolean equals(Object obj) {

		if (obj == this) {
			return true;
		}

		if (obj instanceof Student2) {
			Student2 other = (Student2) obj;
			return Objects.equals(name, other.name) && rollNo == other.rollNo;
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, rollNo);
	}

//	public boolean equals(Object obj) {
//		try {
//			int rollNo1 = this.rollNo;
//			StringDemo name1 = this.name;
//
//			if(obj == null)
//				return false;
//			
//			Student2 std2 = (Student2) obj;
//			int rollNo2 = std2.rollNo;
//			StringDemo name2 = std2.name;
//
//			// Primitive data types '==' only (No Methods) and FOR String (Object) METHODS
//			// are applicable
//			if (rollNo1 == rollNo2 && name1.equals(name2))
//				return true;
//			else
//				return false;
//		} catch (ClassCastException CE) {
//			return false;
//		}
//
//	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student2 s1 = new Student2(101, "Kasi");
		Student2 s2 = new Student2(101, "Teja");
		Student2 s3 = new Student2(101, "Kasi");
		Student2 s4 = s1;
		Student2 s5 = null;
		Student2 s6 = null;

		System.out.println(s1.equals(s2)); // false
		System.out.println(s1.equals(s3)); // * true
		System.out.println(s1.equals(s4)); // true
		System.out.println(s1.equals(s5)); // false
		System.out.println(s1.equals("Satya")); // false
//		System.out.println(s6.equals(s5));  // NPE
		

		System.out.println("=-------------------=");

		// Don't use '==' for Objects equality, Not good Practice, Here we wont get NPE
		// Properly
		System.out.println(s1 == s2); // false
		System.out.println(s1 == s3); // false
		System.out.println(s1 == s4); // true
		System.out.println(s1 == s5); // false
		System.out.println(s6 == s5); // true

	}

}
