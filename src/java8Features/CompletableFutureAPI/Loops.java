package java8Features.CompletableFutureAPI;

public class Loops {
	
	public void m3() {
		
		for(int i=0; i<10; i++)
		{
			System.out.println(i + " m3 NoFuture API1 " +Thread.currentThread().getName());
		}
	}
	
	public void m4() {
		
		for(int i=0; i<10; i++)
		{
			System.out.println(i + " m4 NoFuture API2 " +Thread.currentThread().getName());
		}
	}

}
