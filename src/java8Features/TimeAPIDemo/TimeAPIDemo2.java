package java8Features.TimeAPIDemo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TimeAPIDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String bancsBusinessDate = "2021-12-01T23:59:59";
		String policyCommencementDate = "2012-10-04"; // "1992-10-04";
		System.out.println("current date " + bancsBusinessDate);
		System.out.println("policy start date " + policyCommencementDate);

		LocalDate currentDate = LocalDate.parse(bancsBusinessDate.split("T")[0],
				DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		LocalDate polStartDate = LocalDate.parse(policyCommencementDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		System.out.println("currentDate " + currentDate);
		System.out.println("polStartDate " + polStartDate);

		// Policy started More than 10 years back, Need last 10 years data only
		// Policy started less than 10 years only, Need data from Policy Start Date
		LocalDate startDate = polStartDate.isAfter(currentDate.minusYears(10)) ? polStartDate
				: currentDate.minusYears(10);
		System.out.println("startDate " + startDate);

		String formatStartDate = startDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
		System.out.println("formatStartDate " + formatStartDate);

	}
}
