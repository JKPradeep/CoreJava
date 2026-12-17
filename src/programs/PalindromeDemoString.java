package programs;

public class PalindromeDemoString {

	public static void main(String[] args) {
		
		String s = "PradarP";
		
		String ns = "";
		
		for(int i=s.length()-1; i>=0; i--)
		{
			ns = ns + s.charAt(i); 	
		}
		
		if(s.equals(ns))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}

	}

}
