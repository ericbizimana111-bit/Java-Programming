import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadPoolMain {
    public static void main(String[] args) throws InterruptedException , ExecutionException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        // executorService.execute(null); // we put a runnable object ( task we need to // execute)

        Future<Integer> task1 = executorService.submit(() -> {
            System.out.println("paid with MoMo");
            return 100;
        });

        Future<Integer> task2 = executorService.submit(() -> {
            System.out.println("Paid with Bank");
            return 600;
        });

        int val1 = task1.get();
        int val2 = task2.get();
        int tot = val1 + val2;
        System.out.println(tot);
    

        // for (int i = 1; i <= 10; i++) {
        //     int taskId = i;
        //     // lamda expression
        //     executorService.execute(() -> {
        //         System.out.println("Task" + taskId + "executed");
        //     });
        // }
        System.out.println("all task have beeen executed"); // being use by the main thread , use Join to let main // thread wait for the first thread4

        executorService.shutdown();
    }
}
