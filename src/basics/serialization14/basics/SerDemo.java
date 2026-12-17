package basics.serialization14.basics;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// Serialization
		FileOutputStream fileOutputStream = new FileOutputStream("D:\\Java\\Java Progamming\\Files\\serialzbleFile.ser");
		ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

		Employee e = new Employee();
		e.seteId(20);
		e.seteName("pradeep");
		e.setePlace("Hyd");
		Employee.setOfficeName("TCS");

		objectOutputStream.writeObject(e);

		objectOutputStream.close();
		fileOutputStream.close();

	}

}
