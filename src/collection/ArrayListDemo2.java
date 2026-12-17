package collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList l = new ArrayList();
		l.add(1);
		l.add(1019);
        l.add(203);
        l.add("Pradeep");
        //System.out.println(l);
        
        l.add(2, "Kasi");		// Add as per Index
        //System.out.println(l);
        
        l.remove("Pradep");			// Remove as per Index
        //System.out.println(l);
        
        l.add("Kasi");			// Add object
       // System.out.println(l);
        
        l.remove("Kasi");		// Remove Object
        System.out.println(l);
        
        l.remove(String.valueOf("1019"));
        
        for(int i=0; i<l.size(); i++)
        {
        	System.out.println(l.get(i));
        }
        
	}

}
