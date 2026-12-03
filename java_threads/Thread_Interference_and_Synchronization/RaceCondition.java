package Thread_Interference_and_Synchronization;

class SharedData {
    int number = 0;

    void add() {
        number++;
    }
}

class RaceConditionMain{
        public static void main(String[] args) throws InterruptedException {

        SharedData data = new SharedData();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                data.add(); //calling the function
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                data.add(); //calling the function
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected value: 20000");
        System.out.println("Actual value: " + data.number);
    }
}
// Here will be racing condition 


// . Demonstrate how two threads accessing shared data can produce unexpected results.
// When two threads access the same shared variable without proper synchronization, their operations may overlap.

// This can cause a race condition, where the final result depends on the order in which threads execute.


// Expected value: 20000
// Actual value: 15782
