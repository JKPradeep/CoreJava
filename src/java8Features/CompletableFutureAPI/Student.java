package java8Features.CompletableFutureAPI;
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

	public String college;

	public int getRollNo() {
		return rollNo;
	}

	public String getName() {
		return name;
	}

	public String getCollege() {
		return college;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", college=" + college + "]";
	}

}
