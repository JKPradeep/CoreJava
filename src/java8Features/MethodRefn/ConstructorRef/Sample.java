package java8Features.MethodRefn.ConstructorRef;

public class Sample {

	int sId;
	String sName;

	// Similar to Setters
	public Sample(int sId, String sName) {
		super();
		this.sId = sId;
		this.sName = sName;
	}

	@Override
	public String toString() {
		return "Sample [sId=" + sId + ", sName=" + sName + "]";
	}

	public int getsId() {
		return sId;
	}

	public String getsName() {
		return sName;
	}

	public void setsId(int sId) {
		this.sId = sId;
	}

	public void setsName(String sName) {
		this.sName = sName;
	}

}
