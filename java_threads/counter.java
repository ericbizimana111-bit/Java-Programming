
class Counter {
    int count = 0;

    public synchronized void increment() {
        count++;
    }

    public void display() {
        System.out.println("Final count: " + count);
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                c.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                c.increment();
            }
        });

        // Start both threads
        t1.start();
        t2.start();

        // Wait for both threads to finish
        t1.join();
        t2.join();

        // Display the result
        c.display();
    }
}