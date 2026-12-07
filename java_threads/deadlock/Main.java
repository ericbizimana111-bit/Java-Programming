package deadlock;

public class Main {

    // static means a variable belongs to the class itself, rather than to an
    // individual object created from that class.

    static Object lock1 = new Object();
    static Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1 holds lock1");
                synchronized (lock2) {
                    System.out.println("Thread 1 holds lock2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2 holds lock2"); //Thread 1 acquires lock1 and waits for lock2.
                synchronized (lock1) {
                    System.out.println("Thread 2 holds lock1");
                }
            }
        }); 

        t1.start();
        t2.start();
       
        t1.join();
        t2.join();

    }
}

// Imagine two people in a narrow doorway:
// - Person A blocks the door, waiting for Person B to move.
// - Person B blocks another door, waiting for Person A to move.
// - Neither moves because each is waiting for the other.
// Both are stuck! That's a DEADLOCK.

// In Java:
// - Thread 1 holds Lock 1 and waits for Lock 2.
// - Thread 2 holds Lock 2 and waits for Lock 1.
// Deadlock = Two or more threads waiting forever for each other to release resources.