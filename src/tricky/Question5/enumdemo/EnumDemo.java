package tricky.Question5.enumdemo;

public class EnumDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EnumDemo ed = new EnumDemo();

		//ed.checkDay("Monday");
		//ed.checkSwitch(Week.Sunday);
		ed.checkLatestSwitch(Week.Sunday);

	}

	private void checkDay(String day) {
		if (day.equals(Week.Monday.toString()) || day.equals(Week.Tuesday) || day.equals(Week.Wednesday))
			System.out.println("WFH"); 
		else if (day.equals(Week.Thursday) || day.equals(Week.Friday) || day.equals(Week.Saturday))
			System.out.println("WFO");
		else
			System.out.println("Holiday"); 

	}

	private void checkSwitch(Week day) {

		switch(day) {
		case Monday, Tuesday, Wednesday:
			System.out.println("WFH");
			break;
		case Thursday, Friday, Saturday:
			System.out.println("WFO");
			break;
		case Sunday:
			System.out.println("Holiday");
			break;
		default:
			System.out.println("error");
		}
		
		
	}
	
	private void checkLatestSwitch(Week day) {

		// -> is introduced which eliminates break statement
		switch(day) {
		case Monday, Tuesday, Wednesday->
			System.out.println("WFH");
	
		case Thursday, Friday, Saturday ->
			System.out.println("WFO");
			
		case Sunday ->{
			System.out.println("Holiday");
			System.out.println("Sunday");
		}
		
		default ->
			System.out.println("error");
		}
		
		
	}


}
