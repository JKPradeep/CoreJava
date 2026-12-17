package programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// How Substring causes Memory Leak in JAVA ? How Substring works in JAVA
public class Substring_MemoryLeak {

	public static void main(String[] args) {

		String bigString = new String(new byte[100000]);  // HeapMemory
		
		String smallString = bigString.substring(0, 2);   // WhenEver we call subString -> It calls bigString -> Memory Retained even if not required
														  // Memory Leak in Java
		
		bigString = null;						// Will not go to Garbage Collector
		
		
//		To Overcome Problem
		String smallStringV = bigString.substring(0, 2).intern();
														// intern() - Stores in StringPool -> JDK 6
		
		// jdk 7 - Already Handled by Sun MicroSystems
		
	}

}
