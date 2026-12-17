package collection;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class HashMapDemo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<Integer, String> m1 = new HashMap<Integer, String>();       // What z the Difference
		
		
		HashMap<Integer, String> m = new HashMap<Integer, String>();   
		
		m.put(101, "kasi");
		m.put(102, "Pradeep");
		m.put(103, "Satya");
		m.put(104, "Ram");
		
		int s = m.size();
		System.out.println(s);
		
		System.out.println(m.isEmpty());
		
		System.out.println(m);        // {101=kasi, 102=Pradeep, 103=Satya, 104=Ram}
		
		Set<Integer> ss  = m.keySet();  
		System.out.println(ss);     // [101, 102, 103, 104]
		
		Collection<String> c = m.values();
		System.out.println(c);      // [kasi, Pradeep, Satya, Ram]
		
		Set<?> es  =  m.entrySet();
		System.out.println(es);         // [101=kasi, 102=Pradeep, 103=Satya, 104=Ram]
		
		
		// using forEach Loop
		for(Entry<Integer, String> entry : m.entrySet())
		{
			System.out.println(entry.getKey() +" ------ "+entry.getValue() );
			
		}
		
		
		// using Iterator
		Iterator<?> itr = es.iterator();  // Map is a Not Collection, For Iterator use EntrySet  
		
		while(itr.hasNext())
		{
			Entry<Integer, String> mm = (Entry<Integer, String>) itr.next();
								// Downcasting from Collection Object to Map Object
			
			System.out.println(mm.getKey() + " " + mm.getValue());
		}
		
		
		
		// To make it Synchronize
		Map<Integer, String> ms = Collections.synchronizedMap(m);
		System.out.println(ms);                    // {101=kasi, 102=Pradeep, 103=Satya, 104=Ram}
		
		
	}

}
