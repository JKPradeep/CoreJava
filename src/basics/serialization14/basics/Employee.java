package basics.serialization14.basics;

import java.io.Serializable;

public class Employee implements Serializable {

	/**
	 * 
	 */
//	private static final long serialVersionUID = -7967969862613202979L;

	/**
	 * 
	 */
//	private static final long serialVersionUID = -4846684994201824958L;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;            // Preferrable

	private int eId;

	private transient String eName;

	private String ePlace;
	
	private static String officeName;

	public int geteId() {
		return eId;
	}

	public String geteName() {
		return eName;
	}

	public String getePlace() {
		return ePlace;
	}

	public static String getOfficeName() {
		return officeName;
	}

	public void seteId(int eId) {
		this.eId = eId;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public void setePlace(String ePlace) {
		this.ePlace = ePlace;
	}

	public static void setOfficeName(String officeName) {
		Employee.officeName = officeName;
	}

	@Override
	public String toString() {
		return "Employee [eId=" + eId + ", eName=" + eName + ", ePlace=" + ePlace + "]";
	}







}
