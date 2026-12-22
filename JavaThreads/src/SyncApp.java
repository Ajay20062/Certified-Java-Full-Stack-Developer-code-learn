import java.util.concurrent.CountDownLatch;
import static java.util.concurrent.Executors.newSingleThreadScheduledExecutor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

class Printer {
    void printDocuments(int numOfCopies, String docName) {
        ScheduledExecutorService scheduler = newSingleThreadScheduledExecutor();
        CountDownLatch completed = new java.util.concurrent.CountDownLatch(numOfCopies);

        scheduler.scheduleAtFixedRate(new Runnable() {
            private int copy = 1;

            @Override
            public void run() {
                System.out.println(">> Printing " + docName + "  " + copy++);
                completed.countDown();
            }
        }, 0, 500, TimeUnit.MILLISECONDS);

        try {
            completed.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            scheduler.shutdownNow();
        }
    }
}

class MyThread extends Thread {

    Printer pRef;

    MyThread(Printer p) {
        pRef = p;
    }

    @Override
    public void run() {
        pRef.printDocuments(10, "John's Profile.pdf");
    }
}

class YourThread extends Thread {

    Printer pRef;

    YourThread(Printer p) {
        pRef = p;
    }

    @Override
    public void run() {
        pRef.printDocuments(10, "Fionna's Profile.pdf");
    }
}

public class SyncApp {
    public static void main(String[] args) {
        System.out.println(" == Application Started == ");

        Printer printer = new Printer();
        printer.printDocuments(10, "IshantsProfile.pdf");

        System.out.println();
        System.out.println();
        MyThread mRef = new MyThread(printer);
        YourThread yRef = new YourThread(printer);
        mRef.start();
        yRef.start();

        System.out.println(" == Application Finished == ");
    }
}
