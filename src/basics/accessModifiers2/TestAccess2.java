package basics.accessModifiers2;

import basics.accessModifiers.Student;

public class TestAccess2  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s4 = new Student();
		System.out.println(s4.pubName);
//		System.out.println(s4.defName);		 // Default Restricted   : Accessible WithIn Package
//		System.out.println(s4.proName);      // Protected Restricted : Accessible WithIn Package / Derived Class
//		System.out.println(s4.priName);      // Private Restricted   : Accessible WithIn Class

	}

}
