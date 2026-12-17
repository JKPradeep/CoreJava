package basics.Immutablility;

public class Children extends Teacher{

    private String cName;
    
	public Children(int id, String name, String subject, String cName) {
		super(id, name, subject);
		this.cName = cName;
		// TODO Auto-generated constructor stub
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

//	@Override
//	public String toString() {
//		return "Children [cName=" + cName + "]";
//	}
}
