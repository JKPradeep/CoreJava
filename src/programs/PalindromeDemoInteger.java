package programs;

public class PalindromeDemoInteger {

	public static void main(String[] args) {

		int num = 12521;

		int numc = num;

		int rev = 0;

		while (numc != 0) {
			int rem = numc % 10;
			rev = rev * 10 + rem;
			numc = numc / 10;
		}

		System.out.println(rev);

		if (num == rev) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}

}
