package Level1;
import java.util.Scanner;
public class FactorialRecursion {

    static long factorial(int n) {
        if (n < 0) return -1;
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        long result = factorial(n);
        if (result == -1)
            System.out.println("Factorial not defined for negative numbers");
        else
            System.out.println("Factorial: " + result);
    }
}
