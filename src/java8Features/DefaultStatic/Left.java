package java8Features.DefaultStatic;

public interface Left {
	
	default void m1() {
		System.out.println("Left --");
	}

}
