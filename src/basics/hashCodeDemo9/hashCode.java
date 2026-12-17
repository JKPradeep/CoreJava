package basics.hashCodeDemo9;
/**
 * 
 */

/**
 * @author jkpra
 *
 */
public class hashCode {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Object s = new Object();

		System.out.println(s.hashCode()); // 2008362258
		System.out.println(s.toString()); // java.lang.Object@77b52d12

		Object s1 = new Object();
		System.out.println(s1.hashCode()); // 760563749
		System.out.println(s1.toString()); // java.lang.Object@2d554825

		System.out.println(s.equals(s1)); // false

	}

}
