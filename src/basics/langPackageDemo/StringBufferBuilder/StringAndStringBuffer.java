package basics.langPackageDemo.StringBufferBuilder;

public class StringAndStringBuffer {

	public static void main(String[] args) {
		  // TODO Auto-generated method stub

		String s1 = new String("Kasi");
		String s2 = new String("Kasi");
		System.out.println(s1 == s2);       // Reference Comparison (Address also) : New Objects                 // false
		System.out.println(s1.equals(s2));  // StringDemo Class : Content Comparison. equals() method Overridded // true

		
		StringBuffer sb1 = new StringBuffer("Kasi");  
		StringBuffer sb2 = new StringBuffer("Kasi"); 
		System.out.println(sb1 == sb2);      // Reference Comparison (Address also) : New Objects   // false
		System.out.println(sb1.equals(sb2)); // Object Class: No Override : So Reference Comparison // false
		
		
		String st1 = "Kasi";
		String st2 = "Kasi";
		System.out.println(st1 == st2); 	 // Reference Comparison (Address also) : Same Object - String Pool   // true
		System.out.println(st1.equals(st2)); // StringDemo Class : Content Comparison. equals() method Overridded // true

	}
}
