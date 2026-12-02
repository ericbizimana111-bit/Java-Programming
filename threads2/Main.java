package threads2;


class BankAccount {
    private double balance = 0;

    // Thread 1: Receive money
    public synchronized void receiveMoney(double amount) {
        balance += amount;
        System.out.println("Money received: $" + amount);
        notify();
    }

    // Thread 2: Display received money
    public synchronized void displayMoney() {
        while (balance == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Current bank balance: $" + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        // Thread 1
        Thread receiver = new Thread(() -> {
            account.receiveMoney(500);
        });

        // Thread 2
        Thread display = new Thread(() -> {
            account.displayMoney();
        });

        display.start();
        receiver.start();
    }
}

