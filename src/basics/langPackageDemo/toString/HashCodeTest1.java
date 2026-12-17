package basics.langPackageDemo.toString;

public class HashCodeTest1 {

	int i;
	
	public HashCodeTest1(int i) {
		super();
		this.i = i;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashCodeTest1 a = new HashCodeTest1(10);
		HashCodeTest1 b = new HashCodeTest1(100);
		
		System.out.println(a); //  getClass().getName() + "@" + Integer.toHexString(hashCode());
		System.out.println(b);
		
	}

	
	// Default HashCode by JVM
}
