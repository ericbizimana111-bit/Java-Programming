package Thread_Interference_and_Synchronization.synchronized_lock;

import java.util.concurrent.locks.ReentrantLock;

/*
// Types of locks in Java
// 1. Intrinsic locks (Monitor locks): Built into every Java object and used through the synchronized keyword.
// 2. ReentrantLock: A lock provided by the java.util.concurrent.locks package. It allows more flexible locking and unlocking.

///////////////// the first one 1. Intrinsic locks (Monitor locks): Built into every Java object and used through th ////////////////

class SharedCounter{
    int counter = 0;

    //this is the synchronized lock
    synchronized void increment(){
        counter++;
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {
        
        SharedCounter counter = new SharedCounter();

        Thread t1 = new Thread(() -> {

            for(int i = 0; i <= 1000; i++){
                counter.increment();
            }
            }

        );

        Thread t2 = new Thread(() -> {
            for(int i = 0; i <= 1000; i++){
                counter.increment();
            }
        }

        );

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        
        System.out.println("Final increment");

        

    }
    
}
 */

// 2. ReentrantLock: A lock provided by the java.util.concurrent.locks package. It allows more flexible locking and unlocking

class Counter {

    int count = 0;

    ReentrantLock lock = new ReentrantLock();

    void increment() {

        lock.lock(); //acquires lock

        try { // try : executes the code that needs protection.

            count++;

        } finally { //Finally : executes wether an exception occurs or not (with a few exceptional JVM termination cases)

            lock.unlock();

        }

    }

}

public class Main {

    public static void main(String[] args) throws InterruptedException {


        Counter count = new Counter();


        Thread t1 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                count.increment();
            }
        });


        Thread t2 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                count.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("final increment" + ' ' + count.count);

    }

}