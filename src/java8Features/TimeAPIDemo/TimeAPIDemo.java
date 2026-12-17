package java8Features.TimeAPIDemo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TimeAPIDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LocalDate today = LocalDate.now();
		System.out.println("today : " + today); // 2022-03-19
		System.out.println("today.plusDays(14) : " + today.plusDays(14)); // 2022-04-02
		System.out.println("today.getMonth() : " + today.getMonth());
		System.out.println("today.getMonthValue() : " + today.getMonthValue());
		System.out.printf("%d-%d-%d\n", today.getDayOfMonth(), today.getMonthValue(), today.getYear());

		////////////////

		LocalTime timeonly = LocalTime.now(); // 12:26:53.692230200
		System.out.println(timeonly);
		int HH = timeonly.getHour();
		int mm = timeonly.getMinute();
		int ss = timeonly.getSecond();
		int ns = timeonly.getNano();

		System.out.printf("%d:%d:%d:%d\n", HH, mm, ss, ns);

		////////////////

		LocalDateTime dateAndTime = LocalDateTime.now();
		System.out.println(dateAndTime); // 2022-03-19T12:26:53.692230200

		////////////////

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String f = dateAndTime.format(formatter);
		System.out.println(f); // 19-03-2022 12:26:53

		DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-..yyyy");
		String t = today.format(formatter2);
		System.out.println(t); // 19-03-..2022

		////////////////

		LocalDate dob = LocalDate.of(1993, 02, 13);
		System.out.println(dob); // 1993-02-13

	}

}
