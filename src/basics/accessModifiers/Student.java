package basics.accessModifiers;

public class Student {
	
	public String pubName = "PUBLICname";
	
	String defName = "DEFAULTname";
	
	protected String proName = "PROTECTEDname";
	
	private String priName = "PRIVATEname";

	
	public static void main(String[] args)
	{
		Student s1 = new Student();
		System.out.println(s1.pubName);
		System.out.println(s1.defName);
		System.out.println(s1.proName);
		System.out.println(s1.priName);	
	}
	
}
