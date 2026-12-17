package tricky.Question6.list;

import java.util.ArrayList;
import java.util.List;


//List<Integer> a = new ArrayList<>(List.of(12, 45, 56, 67));  // While removing ArraySize is not Fixed, It will reduce. So use ArrayList
//List<Integer> b = List.of(67, 45, 34, 46, 67, 87);

//Subtract List a -  List b
public class ListofDemo {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<Integer>(List.of(12, 45, 56, 67,67,67));
		List<Integer> b = List.of(67, 45, 34, 46, 67, 87);
		a.removeAll(b);
		System.out.println(a);
	}
}
