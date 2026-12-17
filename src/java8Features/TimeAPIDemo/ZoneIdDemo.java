package java8Features.TimeAPIDemo;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZoneIdDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ZoneId z = ZoneId.systemDefault();
		System.out.println(z);
		
		ZoneId londonZone = ZoneId.of("Europe/London");
		ZonedDateTime londonTime = ZonedDateTime.now(londonZone);
		System.out.println(londonTime);
		
		System.out.println(ZoneId.getAvailableZoneIds());
	}

}
