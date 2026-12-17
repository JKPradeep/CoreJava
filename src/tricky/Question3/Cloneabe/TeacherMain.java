package tricky.Question3.Cloneabe;

public class TeacherMain {

	public static void main(String[] args) throws CloneNotSupportedException {
		Teacher t1 = new Teacher();
		
		t1.setId(101);
		t1.setName("Leela");
		
		System.out.println(t1);
		
		Teacher t2 = (Teacher) t1.clone();
		
		t2.setName("Pradeep");
		System.out.println(t1);
		System.out.println(t2);
		
	}
}
