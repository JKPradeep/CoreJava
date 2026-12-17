package basics.serialization14.basics;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerDemo {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub

		// Deserialization
		FileInputStream fileInputStream = new FileInputStream("D:\\Java\\JavaProgamming\\Files\\serialzbleFile.ser");
		ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

		Employee retObj = (Employee) objectInputStream.readObject();

		System.out.println(retObj);
		objectInputStream.close();
		fileInputStream.close();

	}

}
