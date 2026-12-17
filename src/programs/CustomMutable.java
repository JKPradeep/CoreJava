package programs;

import java.util.Date;

public final class CustomMutable {

	private final int id;

	private final String name;

	private final Date dob;

	public CustomMutable(int id, String name, Date dob) {
		super();
		this.id = id;
		this.name = name;
		this.dob = dob;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Date getDob() {
//		return dob;
		return new Date(dob.getTime());           // Immutable
	}

	@Override
	public String toString() {
		return "CustomMutable [id=" + id + ", name=" + name + ", dob=" + dob + "]";
	}

}
