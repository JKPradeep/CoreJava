package java8Features.TimeAPIDemo;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;

public class TimeAPIDemo4 {

	public static void main(String[] args) {

		Timestamp ts = Timestamp.from(Instant.now());

		System.out.println(ts);

		System.out.println(ts.getHours());

		LocalDateTime lts = ts.toLocalDateTime();
		System.out.println(lts);
		System.out.println(lts);
		
		
// 		getYear()
//		getMonthValue()
//		getDayOfMonth
//		getHour
//		getMinute
//		getSecond
//		getNano
		
		
		
		
	
		// Timestamp.valueOf(LocalDateTime) ==> Convert to TimeStamp
	}

}
