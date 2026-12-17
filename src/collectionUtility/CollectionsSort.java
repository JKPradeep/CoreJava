package collectionUtility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = new ArrayList<Integer>();
		
		l.add(30);
		l.add(230);
		l.add(130);
		l.add(10);
		l.add(4000);
		
		System.out.println(l);
		
		Collections.sort(l);
		System.out.println(l);
		
		Collections.reverse(l);
		System.out.println(l);
		
		Object[] ar = l.toArray();   // Converts into Object Array
		
		System.out.println(ar);
		
		for(Object v : ar)
		{
			System.out.println(v);
		}
	
	}

}
