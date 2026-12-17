package genericsDemo;

public class Test1<T> {
	
	T obj;

	public Test1(T obj) {
		super();
		this.obj = obj;
	}

	
//	public void setObj(T obj) {               
//		this.obj = obj;
//	}
	
//	 We can use either Setter / Constructor for Setting Object
		
	public T getObj() {
		return obj;
	}


	@Override
	public String toString() {
		return "HashCodeTest1 [obj=" + obj + "]";
	}


}
