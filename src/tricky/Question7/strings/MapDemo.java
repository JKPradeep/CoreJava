package tricky.Question7.strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

import javax.swing.plaf.multi.MultiViewportUI;

public class MapDemo {
	
	public static void main(String[] args) {
		
		String s1 = "Leela";
		String s2 = new String("Leela");

	    Set<String> set1 =  new HashSet<String>();
	    set1.add(s1);
	    set1.add(s2);
	    
	    System.out.println(set1);

	    /////////////////
	    
		String s3 = "Krish";
		String s4 = new String("Krish");

		 Map<String, String> m =  new HashMap<String, String>();
	    m.put(s3, "thf");
	    m.put(s4, "thf");
	    System.out.println(m);
	    
	    //////////////
	    Map<String, String> im =  new IdentityHashMap<String, String>();
	    im.put(s3, "thf");
	    im.put(s4, "thf");
	    im.put("Krish", "thf");
	    System.out.println("Identity " + im);
	    
	    /////////////
	    
//	    import org.springframework.util.LinkedMultiValueMap;
//	    import org.springframework.util.MultiValueMap;
//	    MultiValueMap<String, String> result = new LinkedMultiValueMap<>();
	    
		
	}

    

}
