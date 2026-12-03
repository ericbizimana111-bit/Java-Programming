// Using Thread class
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread class is running");
    }
}

// Using Runnable interface
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable interface is running");
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating thread using Thread class
        MyThread t1 = new MyThread();

        // Creating thread using Runnable interface
        MyRunnable obj = new MyRunnable(); //this one accepst the implementation of the of the run method simpley it contains the task 
        Thread t2 = new Thread(obj); // the thread then comes to do the task , and we passed obj because it has a constructor that also allows runnable object 

        // Starting both threads
        t1.start();
        t2.start();
    }
}

