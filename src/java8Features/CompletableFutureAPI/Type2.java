package java8Features.CompletableFutureAPI;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Type2 {

	public void m2(List<Student> stds) {

		Instant istart2 = Instant.now();

		Loops loops = new Loops();
		
		stds.parallelStream().filter(s -> s.getCollege() != "CRR").forEach(s -> {
			System.out.println("PARALLEL " + s.getCollege() + " " + Thread.currentThread().getName());
			
			loops.m3();
			loops.m4();
			
		});
		Instant iend2 = Instant.now();
		System.out.println(ChronoUnit.MILLIS.between(istart2, iend2));
	}

}
