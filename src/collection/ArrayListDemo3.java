
package collection;

import java.util.ArrayList;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> l = new ArrayList<Integer>();
		l.add(1);
		l.add(1019);
        l.add(203);
        System.out.println(l);
		
        // for each
        for(Integer v  : l)
        {
        	System.out.println(v);
        }
        
        System.out.println("Ist index Element "+ l.get(1));
	}

}
