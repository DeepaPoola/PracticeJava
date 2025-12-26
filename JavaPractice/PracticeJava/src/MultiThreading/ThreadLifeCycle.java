package MultiThreading;

class MThread extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is running...");

        try {
            System.out.println(Thread.currentThread().getName() + " is sleeping for 2 seconds.");
            Thread.sleep(2000); // Thread enters Timed Waiting state
            System.out.println(Thread.currentThread().getName() + " woke up.");
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted.");
        }

        System.out.println(Thread.currentThread().getName() + " has finished execution.");
    }
}

public class ThreadLifeCycle {
    public static void main(String[] args) {
    	MThread t1 = new MThread();
    	MThread t2 = new MThread();

        System.out.println("Starting threads...");
        t1.start(); // Moves thread to Runnable state
        t2.start();

        try {
            System.out.println("Main thread waiting for t1 and t2 to finish...");
            System.out.println(Thread.currentThread().getName() + " is running...");
            t1.join(); // Main thread waits for t1 to finish
            t2.join(); // Main thread waits for t2 to finish
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("All threads have finished execution." +Thread.currentThread().getName());
    }
}