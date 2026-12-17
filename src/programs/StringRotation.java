package programs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

// Check whether 2 strings are Rotation of each Other - Clockwise
public class StringRotation {

	public static void main(String[] args) {

		String s = "ABCD";
		String c = "CDAB";

//		Given String : CDAB to become ABCD in How Many Rotations - ClockWise
//		DABC 
//		ABCD ==> Match in 2 rotations

//		length 4 : index 0 1 2 4
//		Given String : ACBD to become ABCD in How Many Rotations - ClockWise
//		CBDA 													: substring(1, len-1) + substring(0,1) 
//		BDAC  
//		DACB ==> Doesn't Match in Max 4 rotations

		for (int i = 1; i <= c.length(); i++) {
//			String ns = c.substring(1) + c.charAt(0);  // Clockwise

			String ns = c.substring(c.length() - 1) + c.substring(0, c.length() - 1); // AntiClockwise

			c = ns;
			if (ns.equals(s)) {
				System.out.println("Rotable String " + i + " Rotations");
				break;
			}
		}

	}
}
