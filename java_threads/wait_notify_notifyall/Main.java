package wait_notify_notifyall;

class Message {

    synchronized void receive() {

        try {
            System.out.println("Waiting for message...");

            wait();

            System.out.println("Message received!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();//interrupts the currently running thread by setting its interrupt flag to true.
//Breaking it down
// - Thread.currentThread() – Gets the thread that is currently executing.
// - .interrupt() – Sets that thread's interrupt status to true.
        }
    }





    synchronized void send() {

        System.out.println("Sending message...");

        notify();
    }
}

public class Main {

    public static void main(String[] args) {

        Message msg = new Message();

        Thread t1 = new Thread(() -> msg.receive());

        Thread t2 = new Thread(() -> msg.send());

        t1.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        t2.start();
    }
}





// This program demonstrates communication between two threads using wait() and notify().

// Let's break it down simply.
// 1. Thread 1 starts (t1)
// t1.start();


// Thread 1 calls:
// msg.receive();


// Inside receive():
// System.out.println("Waiting for message...");
// wait();


// - It prints "Waiting for message..."
// - wait() makes Thread 1 pause.
// - It also releases the object's lock so another thread can use send().
// 2. The main thread sleeps
// Thread.sleep(1000);


// The main thread waits for 1 second before starting Thread 2.

// This gives Thread 1 time to enter the waiting state.
// 3. Thread 2 starts (t2)
// t2.start();


// Thread 2 calls:
// msg.send();


// Inside send():
// System.out.println("Sending message...");
// notify();


// - It prints "Sending message..."
// - notify() wakes up one thread waiting on the same object.
// Here, it wakes up Thread 1.
// 4. Thread 1 continues
// Thread 1 was waiting here:
// wait();


// After being notified, it gets the object's lock again and continues executing:
// System.out.println("Message received!");


// Expected output
// Waiting for message...
// Sending message...
// Message received!