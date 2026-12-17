package basics.accessModifiers;

public class TestAccess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s2 = new Student();
		System.out.println(s2.pubName);
		System.out.println(s2.defName);
		System.out.println(s2.proName);
//		System.out.println(s2.priName);     // Private Restricted WithIn Class

	}

}
