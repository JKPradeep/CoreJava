package basics.multipleArgs8;

public class AddOperation {
	
	public void add(int... a)
	{
		int sum = 0;
		for (int i : a) 
		{
			sum+= i;	
		}
		
		System.out.println(sum);
	}

}
