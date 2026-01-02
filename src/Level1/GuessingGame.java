package Level1;
import java.util.Scanner;
import java.util.Random;
public class GuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int number = rand.nextInt(100) + 1;
        int attempts = 5;

        System.out.println("Guess a number between 1 and 100");

        while (attempts > 0) {
            System.out.print("Enter guess: ");
            int guess = sc.nextInt();

            if (guess == number) {
                System.out.println("Correct! You won!");
                return;
            } else if (guess > number) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
            attempts--;
        }
        System.out.println("Out of attempts! Number was: " + number);
    }
}
