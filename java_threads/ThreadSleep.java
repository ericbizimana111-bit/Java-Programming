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

public class ThreadSleep {
    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();

        t1.start();
        Thread.sleep(5000); //calllee //after 2 seconds main gets up and calls t1.interrupt();
        t1.interrupt();
    }
}
// Summary
// Question	Main concept
// 5	Two ways of creating threads
// 6	Java program demonstrating both approaches
// 7	Difference between start() and run()
// 8	Interrupting threads using interrupt()
// 9	Pausing threads using Thread.sleep()

// Conclusion: Java multithreading allows multiple threads to execute concurrently. The Thread class, Runnable interface, start(), run(), interrupt(), and sleep() methods help programmers create and manage threads effectively.


//Here is how the calling and exception passing work in both parts of your code:

// 1. In public static void main(...) (Passes the exception)

// • The Call: Inside main(), you wrote Thread.sleep(2000);. That makes main() the caller and Java's built-in Thread.sleep() the callee.
// • How throws works here: Java's sleep() method is written with throws InterruptedException in its signature. Because main() calls sleep() without a try-catch block, main() adds throws InterruptedException to pass the exception up to the Java Virtual Machine (JVM) if main gets interrupted.

// 2. In public void run() (Catches the exception)

// • The Call: Inside run(), you wrote Thread.sleep(1000);. That makes run() the caller of Thread.sleep().
// • Why run() uses try-catch instead of throws: Java rules do not allow run() to use throws InterruptedException. So when Thread.sleep(1000) passes the exception to its caller (run()), run() is forced to catch and handle it using try-catch.

// Step-by-Step Flow of Your Program

// 1. The JVM calls main().
// 2. main() calls t1.start(), which starts your background thread and triggers run().
// 3. Both main() and run() call Thread.sleep(...) at the same time.
// 4. After 2 seconds (2000 ms), main() wakes up and calls t1.interrupt().
// 5. That wakes up t1 early, causing Thread.sleep(1000) to throw InterruptedException back to its caller (run()), which catches it and prints "Thread was interrupted!".



///////////////  TimeLIne ////////////////////////

// Timeline of Your Code

// • 0.0 seconds:
// 	• main() calls t1.start() and immediately goes to sleep for 2000ms (2 seconds).
// 	• At the exact same moment, t1 starts run(), prints "Thread running: 1", and goes to sleep for 1000ms (1 second).
// • 1.0 second:
// 	• main() is still asleep (it still has 1 second left).
// 	• t1 wakes up from its first 1-second sleep, loops around (i = 2), prints "Thread running: 2", and goes back to sleep for another 1000ms (1 second).
// • 2.0 seconds:
// 	• main() finally wakes up from its 2-second sleep and runs t1.interrupt().
// 	• t1 is right in the middle of its second sleep (i = 2). The interrupt forces t1 to wake up early, throws InterruptedException, prints "Thread was interrupted!", and stops the loop before it ever reaches 3, 4, or 5.


// Thread.sleep(2000) in main() acts as a stopwatch 
// Thread.sleep(1000) in run() acts as a pace-setter



// A static method is a method that belongs to the class itself rather than to a specific object created from that class.
// Because it belongs to the class, you can call it directly using the class name without needing to create an object with the new keyword first.