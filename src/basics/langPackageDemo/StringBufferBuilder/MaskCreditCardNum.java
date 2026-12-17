package basics.langPackageDemo.StringBufferBuilder;

public class MaskCreditCardNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String creditCardNum = "1234-4567-7890-1458";

		StringBuilder maskNo = new StringBuilder("XXXX-XXXX-XXXX-");
		maskNo.append(creditCardNum, 13, 14);
		System.out.println(maskNo);

		
		
		String maskNo1 = "XXXX-XXXX-XXXX-";
		maskNo1 = maskNo1 + creditCardNum.substring(15);
		System.out.println(maskNo1);
		
	}

}
