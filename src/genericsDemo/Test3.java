package genericsDemo;

public class Test3 {
	
	<E> void genericDisplay(E element)
	{
		System.out.println(element.getClass().getName() + " : " + element);
	}

}
