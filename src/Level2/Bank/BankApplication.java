package Level2.Bank;

import java.util.Scanner;

public class BankApplication {
    public class BankingApplication {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            BankAccount acc = new BankAccount();

            while (true) {
                System.out.println("1.Deposit 2.Withdraw 3.Check 4.Exit");
                int c = sc.nextInt();

                switch (c) {
                    case 1 -> acc.deposit(sc.nextDouble());
                    case 2 -> acc.withdraw(sc.nextDouble());
                    case 3 -> acc.checkBalance();
                    case 4 -> System.exit(0);
                }
            }
        }
    }

}
