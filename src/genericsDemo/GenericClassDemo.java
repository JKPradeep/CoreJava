package genericsDemo;

public class GenericClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test1<Integer> iObj = new Test1<Integer>(15);
		System.out.println(iObj.getObj());
		
		Test1<String> sObj = new Test1<String>("Pradeep");
		System.out.println(sObj.getObj());
		
		
		Test2<Integer, String> iSOb1 = new Test2<Integer, String>(14, "Kasi");
		System.out.println(iSOb1.getObj1()+iSOb1.getObj2());
		
		Test2<Integer, Integer> iSOb2 = new Test2<Integer, Integer>(14, 5);
		System.out.println(iSOb2.getObj1()+iSOb2.getObj2());
		
		
	}

}
