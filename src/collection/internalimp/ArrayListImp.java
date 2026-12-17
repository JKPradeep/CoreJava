package collection.internalimp;

import java.util.Arrays;

public class ArrayListImp<T> {

	private Object[] ar;
	private Integer size;

	
	
	 public ArrayListImp() {
		super();
		ar = new Object[10];
		size = 0;
	}

	public void add(Object element) {
		
		if(ar.length == size) {
			resizeArray();
			
		}

		ar[size++] = element;
		
	}
	
	 public void resizeArray() {
		
		 ar = Arrays.copyOf(ar,size*2);
		
	}
	 
	@SuppressWarnings("unchecked")
	public T get(Integer index) {
		
		if(index>size || index<0)
			throw new IndexOutOfBoundsException("index: "+index);
		
		return (T) ar[index];
		
	}
	
	public Integer size() {
		return size;
	}
	 
	
	public static void main(String[] args) {
		ArrayListImp<String> imp = new ArrayListImp<String>();
		imp.add("Leela");
		imp.add("Deepu");
		System.out.println(imp.get(1));
		System.out.println(imp.size());
	}
	
}
