package basics.staticKeyword6;
/**
 * 
 */

/**
 * @author kasi
 *
 */
public class StaticDemo {

	/**
	 * @param args
	 */
	
	static int a = 10;
	
	
	static void display() {
		System.out.println("Diplaying - static method");
	}
	
	
	static
	{
		System.out.println("Static Block");
	}
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(StaticDemo.a);   // className.varName
		
		StaticDemo.display();				 // className.method()
	}

}
