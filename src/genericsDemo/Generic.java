package genericsDemo;

import java.util.ArrayList;
import java.util.List;

public class Generic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Student> stdList = new ArrayList<Student>();
		
		Student s1 = new Student();
		s1.setId(101);
		s1.setName("Kasi");
		s1.setMobileNo(770243);
		
		
		Student s2 = new Student();
		s2.setId(102);
		s2.setName("Pradeep");
		s2.setMobileNo(789331);
		
		stdList.add(s1);
		stdList.add(s2);
		stdList.add(null);           // Null insertion is Possible
//		stdList.add("Jalla");
		
			
		for (Student s :  stdList)
		{
			if(s != null)
			{
				System.out.println(s);
			}
		}
		
		
		
	}

}
