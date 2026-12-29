import java.util.Scanner;

public class PrimePalindrome {

    /**
     * Checks whether a given integer is a prime number.
     */
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks whether a positive integer reads the same forwards and backwards.
     */
    public static boolean isPalindrome(int num) {
        if (num < 0) {
            return false;
        }
        int original = num;
        int reverse = 0;

        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num /= 10;
        }
        return original == reverse;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter value of m (1 <= m < 3000): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input: m must be an integer.");
                return;
            }
            int m = sc.nextInt();

            System.out.print("Enter value of n (1 <= n < 3000): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input: n must be an integer.");
                return;
            }
            int n = sc.nextInt();

            if (m <= 0 || n <= 0 || m >= 3000 || n >= 3000 || m >= n) {
                System.out.println("Invalid input: Ensure 0 < m < n < 3000.");
                return;
            }

            System.out.println("Prime Palindrome numbers between " + m + " and " + n + " are:");
            int count = 0;
            StringBuilder output = new StringBuilder();

            for (int i = m; i <= n; i++) {
                if (isPrime(i) && isPalindrome(i)) {
                    if (count > 0) {
                        output.append(", ");
                    }
                    output.append(i);
                    count++;
                }
            }

            if (count == 0) {
                System.out.println("None");
            } else {
                System.out.println(output.toString());
            }
            System.out.println("Total Prime Palindrome numbers found: " + count);
        }
    }
}