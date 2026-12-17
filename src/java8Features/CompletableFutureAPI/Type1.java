package java8Features.CompletableFutureAPI;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Type1 {

	public void m1(List<Student> stds) {

		Instant istart1 = Instant.now();

		stds.stream().filter(s -> !s.getCollege().equals("CRR")).forEach(s -> {
			System.out.println("SEQUENTIAL " +s.getCollege() + " " + Thread.currentThread().getName());
		});

		Instant iend1 = Instant.now();
		System.out.println(ChronoUnit.MILLIS.between(istart1, iend1));
	}

}
