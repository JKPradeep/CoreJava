package programs;

import java.util.Date;

// Create own Immutable Class from Mutable Object like Date
public class CustomMutable_2 {

	public static void main(String[] args) {

		CustomMutable c = new CustomMutable(101, "Kasi", new Date());

		System.out.println(c);

		c.getDob().setDate(11);

		System.out.println(c);

	}

}
