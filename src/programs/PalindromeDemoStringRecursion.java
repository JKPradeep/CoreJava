package programs;

public class PalindromeDemoStringRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Prad";

		char[] carray = s.toCharArray();

		StringBuilder sb = new StringBuilder(s.length());

		for (int i = s.length() - 1; i >= 0; i--) {
			sb.append(carray[i]);
		}

		System.out.println("=================" + sb.toString());

		System.out.println("Using Recursion " + reverse(s));

	}

	public static String reverse(String s) {

		if (s == null || s.isEmpty())
			return s;

		return s.charAt(s.length() - 1) + reverse(s.substring(0, s.length() - 1));

	}

}
