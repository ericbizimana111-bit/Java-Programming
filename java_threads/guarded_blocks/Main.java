package guarded_blocks;

class SharedData {

    private boolean available = false;

    synchronized void consume() {

        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return; 
            }
        }

        System.out.println("Data is available");

        available = false;
    }

    synchronized void produce() {

        available = true;

        System.out.println("Data produced");

        notify();
    }
}

public class Main {

    public static void main(String[] args) {

        SharedData data = new SharedData();

        Thread t1 = new Thread(() -> data.consume());

        Thread t2 = new Thread(() -> data.produce());

        t1.start();
        t2.start();
    }
}


// Code	Meaning
// Thread.currentThread()	Gets the currently executing thread
// .interrupt()	Sets its interrupted status
// InterruptedException	Indicates that a blocking operation was interrupted