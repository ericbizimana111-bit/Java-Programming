//two main ways of creating a thread:

// 1.Extending the Thread class

/* 
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        t1.run();
    }
}*/



// 2.Implementing the Runnable interface

class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable thread is running");
    }
}

public class Main {
    public static void main(String[] args) {
        MyRunnable t1 = new MyRunnable(); //That object contains the implementation of the run() method. 
        //Thread t1 = new Thread(obj); //The Thread class has a constructor that accepts a Runnable object.
        t1.start();
    }
}    