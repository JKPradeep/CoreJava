package collection;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class HashMapDemo8 {

	public static void main(String[] args) {

		HashMap m = new HashMap();

		String s = "Leela";

		m.put(s, "val1");
		m.put("Leela", 1000);
		m.put(new String("Leela"), 2000);
		m.put("Leela", 1500);
		m.put(new StringBuffer("Leela"), 3000);

		System.out.println(m); // {Leela=3000, Leela=1500}

		
		
		IdentityHashMap w = new IdentityHashMap();

		w.put("Leela", 1000);
		w.put("Leela", 1200);
		w.put(new String("Leela"), 2000);
		w.put(new String("Leela"), 2000);
		w.put(new StringBuffer("Leela"), 3000);

		System.out.println(w); // {Leela=2000, Leela=3000, Leela=1200, Leela=2000}

	}

}
