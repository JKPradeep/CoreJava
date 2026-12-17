package basics.langPackageDemo.StringBufferBuilder;

public class StringAndStringBuffer2 {

	public static void main(String[] args) {
		 // TODO Auto-generated method stub

		String s1 = new String("Kasi");
		s1.concat("Pradeep");
		System.out.println(s1); // Kasi

		StringBuffer sb1 = new StringBuffer("Kasi");
		sb1.append("Pradeep");
		System.out.println(sb1); // KasiPradeep

	}

}
