package java8Features.OptionalClassDemo;

import java.util.Optional;

public class OptionalClassDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] names = new String[5];
		names[0] = "kasi";
		names[1] = "Pradeep";
//		names[2] = "Jalla";

//		Optional<String> o = Optional.ofNullable(names[1]);
		Optional<String> o = Optional.ofNullable(names[2]);

		System.out.println(o);

		if (o.isPresent()) {
			System.out.println("value exists " + names[2].toUpperCase());
		} else {
			System.out.println("value doesn't exist");
		}

	}

}
