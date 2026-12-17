package tricky.Question4.typeCasting;

public class TypeCasting {
	
	static int z=10;
	
	public static void main(String[] args) {
//		int a = 10;
//		Long b = 20l;
//		
//		long c = a;
//		int d = (int)(long) b;
		
		//Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.lang.Long.longValue()" because "null" is null
		//long x = (Long) null;  
		
		long y = 20;
		//System.out.println(y.toString());
		System.out.println(String.valueOf(y));
		
		//System.out.println(a+" "+b+" "+c+" "+d+" "+x);
		TypeCasting t = new TypeCasting();
		t.display();
		System.out.println(z);
	}
	
	void display(){
		z = 11;
		System.out.println(z);
	}

}
