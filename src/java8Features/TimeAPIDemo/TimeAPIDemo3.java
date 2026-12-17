package java8Features.TimeAPIDemo;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class TimeAPIDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LocalDate dob = LocalDate.of(1993, 02, 13);
		LocalDate today = LocalDate.now();

		Period p = Period.between(dob, today);
		System.out.println(p.getYears() + "years " + p.getMonths() + "Months " + p.getDays() + "days");

//		LocalTime start = LocalTime.now();
		Instant istart = Instant.now();

//		LocalTime end = LocalTime.now();
		Instant iend = Instant.now();

//		Duration totalTimeTaken = Duration.between(istart, iend);       
//		System.out.println(totalTimeTaken);

		long timeTaken = ChronoUnit.NANOS.between(istart, iend); // Better to use in Code - Time taken
		System.out.println(timeTaken);

	}

}
