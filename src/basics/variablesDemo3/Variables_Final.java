package basics.variablesDemo3;
/**
 * 
 */

/**
 * @author kasi
 *
 */
public class Variables_Final {

	final static String SCHOOLNAME = "SriChaitanya";
	// final : Capital letters and can't assign any other value

	static String CollegeName = "Narayana";

	public static void main(String[] args) {

//		SCHOOLNAME = "DPS";  - Not possible
		CollegeName = "Sasi";

		System.out.println(Variables_Final.SCHOOLNAME);
		System.out.println(Variables_Final.CollegeName);
	}

}
