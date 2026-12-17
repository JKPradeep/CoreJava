package java8Features.CompletableFutureAPI;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("START...");
		Instant istart = Instant.now();

		List<Student> stds = new ArrayList<Student>();

		for (int i = 1; i < 50; i++) {

			Student s = new Student();
			s.setRollNo(i);
			s.setName("name" + i);
			s.setCollege("college" + i);
			stds.add(s);
		}

		Student s1 = new Student();
		s1.setRollNo(998);
		s1.setName("Kasi");
		s1.setCollege("CRR");

		Student s2 = new Student();
		s2.setRollNo(999);
		s2.setName("Pradeep");
		s2.setCollege("CRR");

		stds.add(s1);
		stds.add(s2);

		System.out.println(stds);

//		Type1 type1 = new Type1();
//		type1.m1(stds);

		System.out.println("-----------------------------------------------=======SSSSSSSS=======----------------------");

		Type2 type2 = new Type2();
		type2.m2(stds);

		
		System.out.println("-----------------------------------------------=======SSSSSSSS=======----------------------");
		
		Instant iend = Instant.now();
		System.out.println(ChronoUnit.MILLIS.between(istart, iend));

	}

}
