package java8Features.TimeAPIDemo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UtilDate {

	public static void main(String[] args) throws ParseException {
		// TODO Auto-generated method stub

		String d1 = "1980-05-04"; // 04 May 1980 // *05 Apr 1980

		String d2 = "20/04/1994";

		String d3 = "05-12-1997";

		// Check d2 is in between d1 and d3

		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-dd-MM");
		Date dateD1 = sdf1.parse(d1);
		System.out.println(dateD1); // Sat Apr 05 00:00:00 IST 1980

		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		Date dateD2 = sdf2.parse(d2);
		System.out.println(dateD2); // Wed Apr 20 00:00:00 IST 1994

		SimpleDateFormat sdf3 = new SimpleDateFormat("dd-MM-yyyy");
		Date dateD3 = sdf3.parse(d3);
		System.out.println(dateD3); // Fri Dec 05 00:00:00 IST 1997

		if (dateD1.before(dateD2) && dateD2.before(dateD3)) {
			System.out.println("dateD2 is in between D1 and D3");
		} else {
			System.out.println("Out of Range");
		}

	}

}
