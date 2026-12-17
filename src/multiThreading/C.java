package multiThreading;

public class C   {

	public static void main(String[] args) {
		
		Runnable r = () -> {
			for(int i=0; i<10; i++)
				{
					System.out.println(i);
				}
		};
		
		Thread t = new Thread(r);
		t.start();
		
		for(int i=20; i<50; i++)
		{
			System.out.println(i);
		}
	}
}

