package java8Features.MapFlatMap;

public class Student {

	private int stdId;

	private String stdName;

	private int age;

	public Student(int stdId, String stdName, int age) {
		super();
		this.stdId = stdId;
		this.stdName = stdName;
		this.age = age;
	}

	public int getStdId() {
		return stdId;
	}

	public void setStdId(int stdId) {
		this.stdId = stdId;
	}

	public String getStdName() {
		return stdName;
	}

	public void setStdName(String stdName) {
		this.stdName = stdName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", stdName=" + stdName + ", age=" + age + "]";
	}

}
