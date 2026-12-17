package basics.serialization14.inheritance;

import java.io.Serializable;

public class AnimalC implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void show()
	{
		System.out.println("Show Method: Parent");
	}

}
