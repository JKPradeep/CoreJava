package multiThreading;

public class Demo17 {

	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread().getThreadGroup().getName());
		System.out.println(Thread.currentThread().getThreadGroup().getParent().getName());
		
		ThreadGroup g = new ThreadGroup("FirstGroup");
		System.out.println(g.getName());
		System.out.println(g.getParent().getName());
		
		ThreadGroup g2 = new ThreadGroup(g, "SecondGroup");
		System.out.println(g2.getName());
		System.out.println(g2.getParent().getName());
	}

}
