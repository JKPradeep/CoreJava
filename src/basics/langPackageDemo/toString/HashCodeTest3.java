package basics.langPackageDemo.toString;

public class HashCodeTest3 {

	int i;
	
	public HashCodeTest3(int i) {
		super();
		this.i = i;
	}
	
	public String toString()
	{
		return i+"";
	}
	
	public int hashCode()
	{
		return i;
	}
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashCodeTest3 a = new HashCodeTest3(10);
		HashCodeTest3 b = new HashCodeTest3(100);
		
		System.out.println(a); 			
		System.out.println(b);          
	}

	// No HashCode Calling
	
}
