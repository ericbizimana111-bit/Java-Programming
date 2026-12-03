
class MyThread extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread running: " + i);
                Thread.sleep(1000); //sleep() is a static method 1000 represent milliseconds // MyThread is the one that sleeps
                //sleep() does not stop the entire Java program. Other threads can continue executing.
            }
        } catch (InterruptedException e) { //If another thread interrupts our sleeping thread, Java wakes it up and throws an InterruptedException.
            System.out.println("Thread was interrupted!");
        }
    }
}

public class join_in_threads {
    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();

        t1.start();
        t1.join();
        System.out.println("t1 is completely finished. Main is exiting now!");
    }
}
// t1.join() pauses the main() thread at that exact line until t1 finishes running all of its code inside run().
// Instead of guessing how many seconds t1 will take with Thread.sleep(), join() forces main() to wait dynamically until t1 is completely done.

// How join() Works

// • Before t1.join(): main() and t1 run side by side at the same time.
// • At t1.join(): The main() thread hits a pause button. It stops executing any further lines in main() and enters a waiting state. (Note: join() also declares throws InterruptedException, so main() still needs throws InterruptedException in its signature).
// • After t1 finishes: Once t1 exits its run() method, main() wakes back up and continues running the rest of its code.