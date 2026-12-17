package basics.constructorDemo3;
/**
 * 
 */

/**
 * @author kasi
 *
 */
public class Student {

	public int rollNo;

	public String name;

//	public Student(int rollNo, StringDemo name) {
//		super();
//		this.rollNo = rollNo;
//		this.name = name;
//	}

	public Student(int rNo, String sname) {
		super();
		rollNo = rNo;
		name = sname;
	}

	public Student() {
		super();
	}

//	Constructor: No return Type & ConstructorName is same as ClassName

}
