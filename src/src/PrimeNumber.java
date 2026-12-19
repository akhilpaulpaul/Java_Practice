import java.util.Scanner;

public class PrimeNumber {
    static void main() {
        System.out.println("Prime number");

        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        System.out.println("The number " + num + " is: " + (isPrime(num) ? "prime" : "not prime"));
    }

    static boolean isPrime(int num) {
        int i = 2;
        if (num <= 1) {
            return false;
        }

        while (i <= num / i) {
            if (num % i == 0) {
                return false;
            }
            i++;
        }

        return true;
    }
}