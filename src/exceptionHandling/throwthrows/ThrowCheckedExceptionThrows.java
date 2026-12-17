package exceptionHandling.throwthrows;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ThrowCheckedExceptionThrows {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		FileReader file = new FileReader("abc.txt");  
        BufferedReader fileInput = new BufferedReader(file);  
  
        throw new FileNotFoundException();  
		
	}

}
