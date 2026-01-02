package Level2.Bank;

public class BankAccount {

        double balance = 0;

        void deposit(double amount) {
            balance += amount;
        }

        void withdraw(double amount) {
            if (amount > balance)
                System.out.println("Insufficient funds!");
            else
                balance -= amount;
        }

        void checkBalance() {
            System.out.println("Balance: " + balance);
        }
    }


