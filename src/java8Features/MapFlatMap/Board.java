package java8Features.MapFlatMap;

import java.util.List;

public class Board {

	private List<School> schools;

	public Board(List<School> schools) {
		super();
		this.schools = schools;
	}

	public List<School> getSchools() {
		return schools;
	}

	public void setSchools(List<School> schools) {
		this.schools = schools;
	}

	@Override
	public String toString() {
		return "Board [schools=" + schools + "]";
	}

}
