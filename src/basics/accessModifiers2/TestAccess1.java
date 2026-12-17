package basics.accessModifiers2;

import basics.accessModifiers.Student;

public class TestAccess1 extends Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestAccess1 s3 = new TestAccess1();
		System.out.println(s3.pubName);
//		System.out.println(s3.defName);		 // Default Restricted WithIn Package
		System.out.println(s3.proName); // We can access protected members only by using child class reference.
//		System.out.println(s3.priName);     // Private Restricted WithIn Class

	}

}
