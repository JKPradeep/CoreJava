package java8Features.FunctionalInterfaces.SupplierInterface;

import java.util.Date;
import java.util.function.Supplier;

public class SupplierDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Supplier<Date> s = () -> new Date();

		System.out.println(s.get());
		System.out.println(s.get());

		
		
		
		// Randomly generated 6 Digit OTP
		Supplier<String> ss = () -> {

			String otp = "";

			for (int i = 0; i < 6; i++) {
				otp = otp + (int) (Math.random() * 10);
			}
			return otp;
		};

		System.out.println(ss.get());

	}

}
