package basics.enumDemo10;

public class TestWeek {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String today = "Sun";

		if (today.equals(Week.Sun.toString())) {
			System.out.println("holiday !!!");
		} else {
			System.out.println("No Holiday !!");
		}
	}

}
