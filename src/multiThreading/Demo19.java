package multiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class PrintJob implements Runnable {

    String name;

    PrintJob(String name) {
        this.name = name;
    }

    @Override
    public void run() {

        System.out.println("*** " + name + "... Job started by Thread : " + Thread.currentThread().getName());
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {

        }
        System.out.println(name + "... Job completed.." + Thread.currentThread().getName());
    }
}

public class Demo19 {

    public static void main(String[] args) {

//		PrintJob job = new PrintJob("Pradeep");
//		Thread t = new Thread(job);
//		t.start();

        PrintJob[] jobs = {new PrintJob("Pradeep"),
                new PrintJob("Satya"),
                new PrintJob("Ram"),
                new PrintJob("Jaya"),
                new PrintJob("Jalla")};

        ExecutorService service = Executors.newFixedThreadPool(3);

        for (PrintJob job : jobs) {
            service.submit(job);
        }
        service.shutdown();
    }

}
