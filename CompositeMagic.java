import java.util.*;

class CompositeMagic {
    public static boolean isComposite(int num) {
        if (num <= 3)
            return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return true;
        }
        return false;
    }

    public static int digitSum(int num) {
        while (num > 9) {
            int temp = 0;
            while (num > 0) {
                temp += num % 10;
                num /= 10;
            }
            num = temp;
        }
        return num;
    }

    public static boolean isMagic(int num) {
        return digitSum(num) == 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of m (m < n): ");
        int m = sc.nextInt();
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        if (m >= n || m <= 0 || n <= 0) {
            System.out.println("INVALID INPUT");
            sc.close();
            return;
        }

        int count = 0;
        System.out.println("THE COMPOSITE MAGIC INTEGERS ARE:");
        for (int i = m; i <= n; i++) {
            if (isComposite(i) && isMagic(i)) {
                if (count > 0)
                    System.out.print(",");
                System.out.print(i);
                count++;
            }
        }

        if (count == 0)
            System.out.println("NIL");
        else
            System.out.println();

        System.out.println("FREQUENCY OF COMPOSITE MAGIC INTEGERS IS:" + count);
        sc.close();
    }
}