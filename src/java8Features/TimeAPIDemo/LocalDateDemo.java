package java8Features.TimeAPIDemo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LocalDateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String bancsBusinessDate = "2021-12-01T23:59:59";
		String policyCommencementDate = "2012-10-04"; // "1992-10-04";
		
		LocalDate b =  LocalDate.parse(bancsBusinessDate.split("T")[0],  DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		
		LocalDate p =  LocalDate.parse(policyCommencementDate,  DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		

		System.out.println(b);
		System.out.println(p);
		
		
	}

}
