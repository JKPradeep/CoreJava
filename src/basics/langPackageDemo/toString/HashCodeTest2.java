package basics.langPackageDemo.toString;

public class HashCodeTest2 {

	int i;
	
	public HashCodeTest2(int i) {
		super();
		this.i = i;
	}

	
	public int hashCode()
	{
		return i;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashCodeTest2 a = new HashCodeTest2(10);
		HashCodeTest2 b = new HashCodeTest2(100);
		
		System.out.println(a); 			// getClass().getName() + "@" + Integer.toHexString(hashCode());
										// 10 is a
		
		System.out.println(b);          //	16 | 100
										//	       6   - 4
		
		
		// Our HashCode by JVM
	}

}
