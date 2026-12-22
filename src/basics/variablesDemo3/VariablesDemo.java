package basics.variablesDemo3;
/**
 * 
 */

/**
 * @author kasi
 *
 */
public class VariablesDemo {

	int i = 10;         // instance variables - Outside a method - Object to be Created
	static int s = 20; // static variables- static keyword for instance variable -
	                  // static : Sharing memory allocation - ClassName.varName

	public static void main(String[] args) {

		int l = 30;    // local variables - Inside a method - Directly accessible

		System.out.println(l);

		System.out.println(VariablesDemo.s);

		VariablesDemo v = new VariablesDemo();
		System.out.println(v.i);

	}

}
