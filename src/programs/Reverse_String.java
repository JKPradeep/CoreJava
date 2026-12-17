package programs;

import java.util.Scanner;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s = new Scanner(System.in).next();
		
		String reverse = "";
		
		char ch;
		
		for(int i=s.length()-1; i>=0; i--)
		{
			ch = s.charAt(i);
			reverse = reverse + ch;
		}
		System.out.println(reverse);
	}

}
