class Account {
    private int balance = 10000; // shared resource

    // Withdraw method (synchronized)
    synchronized void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " wants to withdraw : " + amount);

        // Check for sufficient balance
        while (balance < amount) {
            System.out.println("Insufficient balance for " + Thread.currentThread().getName() + 
                               ". Waiting for deposit...");
            try {
                wait(); // wait until notified (when deposit happens)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Withdraw after balance is sufficient
        balance -= amount;
        System.out.println(Thread.currentThread().getName() + 
                           " completed withdrawal. Remaining balance : " + balance);
    }

    // Deposit method (synchronized)
    synchronized void deposit(int amount) {
        System.out.println(Thread.currentThread().getName() + " is depositing : " + amount);
        balance += amount;
        System.out.println(Thread.currentThread().getName() + 
                           " completed deposit. New balance : " + balance);

        notify(); // notify waiting thread (withdrawer)
    }

    int getBalance() {
        return balance;
    }
}

class WaitingWithdrawalThread extends Thread {
    Account account;
    WaitingWithdrawalThread(Account account) {
        this.account = account;
    }
    public void run() {
        account.withdraw(7000);
    }
}

class NotifyingDepositThread extends Thread {
    Account account;
    NotifyingDepositThread(Account account) {
        this.account = account;
    }
    public void run() {
        account.deposit(5000);
    }
}

public class BankWaitNotifyExample {
    public static void main(String[] args) {
        Account account = new Account();

        WaitingWithdrawalThread t1 = new WaitingWithdrawalThread(account);
        NotifyingDepositThread t2 = new NotifyingDepositThread(account);

        t1.setName("WithdrawThread");
        t2.setName("DepositThread");

        t1.start();
        t2.start();
    }
}
