package Oops.interfaceDemo.calciDemo;

public class CalciImpl implements Calci {

	@Override
	public int add(int a, int b) {
		// TODO Auto-generated method stub
		int c = a+b;
		return c;
	}

	@Override
	public int sub(int a, int b) {
		// TODO Auto-generated method stub
		int c = a-b;
		return c;
	}

	@Override
	public int multiply(int a, int b) {
		// TODO Auto-generated method stub
		int c = a*b;
		return c;
	}

	@Override
	public int divison(int a, int b) {
		// TODO Auto-generated method stub
		int c = a/b;
		return c;
	}

	@Override
	public int sin(int a) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int cos(int a) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	

}
