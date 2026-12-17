package Oops.inheritance.inherit;

public class Inherit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Child1 c1 = new Child1();

		System.out.println(c1.b);   // 30
		c1.show();					// Child1 Show method !!

		System.out.println(c1.a); 	// 40 - How to Access Parent Class 'a' Value in Child Class? super.a in Child Class using super keyword // 40
		c1.display();			   	//  Parent Display Method !!

		System.out.println(c1.x);	// 60
		c1.sh();					// sh - grand !!

		/////////////////////////////////
		
		Child2 c2 = new Child2();	
		
		System.out.println(c2.b);   // 30
		c2.show();					// Child2 Show method !!

		System.out.println(c2.a);	// 20
		c2.display();				// Parent Display Method !!

		System.out.println(c2.x);   // 60
		c2.sh();					// sh - grand !!

		
		///////////// *****Important*****///////////
		// Upcasting - Inheritance
		
		Parent p = new Child1();  	// *****Important*****//
		System.out.println(p.a);	// 20 - DataMembers - TAKES  REFERNCE OBJECT - Parent Class Variable
		System.out.println(p.x);	// 60
 
		p.show();					// Child1 Show method !! - Method - TAKES INITIALISED - Child Class Method
		
	}

}
