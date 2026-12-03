package Thread_Interference_and_Synchronization.Synchronized_blocks;

class Counter{
    int count = 0;

    void increment(){
        synchronized (this) { //this refers to the current object (the Counter object).  it acts like a lock that a thread must first take so that the other thread can not enter it first finsh it's work
            // this keyword acts like a lock 
            count++;
        }
    }
}
//A lock ensures that only one thread at a time can enter a protected section of code when using the same lock.

public class Main {

    public static void main(String[] args) throws InterruptedException {
        
         Counter c = new Counter();

         Thread t1 = new Thread(() -> {
            for(int i = 0; i < 1000; i++){
                c.increment();
            }
         });


         Thread t2 = new Thread(() -> {
            for(int i = 0; i < 1000; i++){
                c.increment();;
            }
         });


         t1.start();
         t2.start();

         t1.join();
         t2.join();

         System.out.println("Final increment" + ' ' + c.count);

    }
    
}

// Differences between synchronized methods and blocks:
// =========================================================
// Synchronized Method	                                         Synchronized Block
//     Synchronizes an entire method.	                               Synchronizes a specific section of code.
//     Uses the synchronized keyword in the method declaration.	       Uses the synchronized keyword inside the method.
//     Simple to implement.	                                           Provides more control.
//     May lock more code than necessary.	                           Can reduce the amount of code protected by a lock.

