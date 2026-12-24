package multiThreading;

class Display {

    synchronized public void wish(String name) {
        for (int i = 1; i < 10; i++) {
            System.out.print("Welcome ");

            try {
                Thread.sleep(1000);
                System.out.println(name);
            } catch (InterruptedException e) {
            }
        }
    }
}

class MyThread10 extends Thread {

    Display d;
    String name;

    public MyThread10(Display d, String name) {
        super();
        this.d = d;
        this.name = name;
    }

    public void run() {
        d.wish(name);
    }
}

public class Demo10 {

    public static void main(String[] args) {

        Display dp = new Display();

        MyThread10 t1 = new MyThread10(dp, "Pradeep");

        MyThread10 t2 = new MyThread10(dp, "Jalla");

        t1.start();
        t2.start();
    }
}
