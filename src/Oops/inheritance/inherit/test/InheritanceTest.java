package Oops.inheritance.inherit.test;

public class InheritanceTest {

    public static void main(String[] args) {

        P p = new C();

		p.show(); // Not Possible - Cannot resolve method 'show' in 'P'
    }
}
