package tricky.Question2.Constructor;

public class StudentMain {

	public static void main(String[] args) {
		Student s1 = new Student(1,"Deepu");
		//Student s2 = new Student();  //this would cause an error as parameterized constructor is overrided
		
		System.out.println(s1.getName());
	}
}
