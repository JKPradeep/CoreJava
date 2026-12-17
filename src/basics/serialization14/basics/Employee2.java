package basics.serialization14.basics;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class Employee2 implements Externalizable {

	private int eId;

	private String eName;

	private String ePlace;

	public int geteId() {
		return eId;
	}

	public String geteName() {
		return eName;
	}

	public String getePlace() {
		return ePlace;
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

	@Override
	public String toString() {
		return "Employee [eId=" + eId + ", eName=" + eName + ", ePlace=" + ePlace + "]";
	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		// TODO Auto-generated method stub
		out.writeInt(eId);
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		eId = in.readInt();
	}

}
