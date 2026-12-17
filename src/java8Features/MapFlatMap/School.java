package java8Features.MapFlatMap;

import java.util.List;

public class School {

	private String schoolName;

	private List<Student> students;

	public School(String schoolName, List<Student> students) {
		super();
		this.schoolName = schoolName;
		this.students = students;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "School [schoolName=" + schoolName + ", students=" + students + "]";
	}

}
