package exceptionHandling.throwthrows;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ThrowCheckedExceptionTryCatchThrows {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		FileReader file = null;
		try {
			file = new FileReader("abc.txt");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  
        BufferedReader fileInput = new BufferedReader(file);  
  
        throw new FileNotFoundException();  
		
	}

}
