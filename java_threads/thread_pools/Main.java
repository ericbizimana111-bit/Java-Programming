package thread_pools;
import java.util.concurrent.*;

// public class Main {
    
//     public static void main(String[] args) {
        
//         //This a thread pool with 2 threads
//         // ExecutorService manages the execution of tasks.
//         // newFixedThreadPool(2) creates a pool with 2 worker threads.


//         ExecutorService e = Executors.newFixedThreadPool(2);

//         e.execute(() -> {
//             System.out.println("Task 1");
//         });
//         e.execute(() -> {
//             System.out.println("Task 2");
//         });

//         e.shutdown(); //this means dont accept any new tasks, finish executing tasks that have already been submitted, and shut down the worker threads when finished.
//     }
// }

// 1. Import the library
// import java.util.concurrent.*;


// Imports Java classes used for managing threads and executing tasks.
// 2. Create a thread pool
// ExecutorService e =
//     Executors.newFixedThreadPool(2);


// - ExecutorService manages the execution of tasks.
// - newFixedThreadPool(2) creates a pool with 2 worker threads.
// Think of it as having 2 workers ready to do jobs.
// 3. Submit tasks
// e.execute(() -> System.out.println("Task 1"));
// e.execute(() -> System.out.println("Task 2"));


// - execute() submits a task for execution.
// - Each lambda represents a task.
// - The two tasks are handled by the thread pool.
// Both tasks can run at the same time because we have 2 worker threads.
// 4. Shut down the executor
// e.shutdown();


// This tells the executor:
// - Don't accept any new tasks.
// - Finish executing tasks that have already been submitted.
// - Shut down the worker threads when finished.
// Important: shutdown() does not immediately stop the tasks.
// Expected output
// Task 1
// Task 2


// The order is not guaranteed. You might see Task 2 printed first.



// public class Main {
//     public static void main(String[] args) {

//         ExecutorService e =
//             Executors.newFixedThreadPool(2);

//         e.execute(() ->
//             System.out.println("Task 1"));

//         e.execute(() ->
//             System.out.println("Task 2"));

//         e.execute(() ->
//             System.out.println("Task 3"));

//         e.shutdown();
//     }
// }

// Important exam revision
// These are the four methods you should remember:
// Java code	Meaning
// Executors.newFixedThreadPool(3)	Creates 3 threads
// executor.execute(task)	Runs a task
// executor.submit(task)	Submits a task and can return a Future
// executor.shutdown()	Stops accepting new tasks






public class Main {
    public static void main(String[] args) throws Exception {

        ExecutorService e = Executors.newFixedThreadPool(2);

        Future<?> task1 = e.submit(() -> System.out.println("Task 1"));

        task1.get(); // Wait until Task 1 finishes

        e.execute(() -> System.out.println("Task 2"));

        e.shutdown();
    }
}

// How does it work?
// - submit() starts Task 1 and returns a Future.
// - task1.get() makes the main thread wait until Task 1 finishes.
// - Only then is Task 2 submitted.
// Output is guaranteed:
// Task 1
// Task 2





// Use a single-threaded executor to run tasks sequentially
// ExecutorService e = Executors.newSingleThreadExecutor();

// e.execute(() -> System.out.println("Task 1"));
// e.execute(() -> System.out.println("Task 2"));

// e.shutdown();