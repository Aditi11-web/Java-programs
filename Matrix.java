import java.util.Scanner;

public class Matrix {
    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            if (!sc.hasNext()) {
                throw new IllegalStateException("Unexpected end of input.");
            }
            System.out.print("Please enter a valid integer: ");
            sc.next();
        }
        return sc.nextInt();
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the size of matrix (3 to 9): ");
            int m = readInt(sc);

            if (m <= 2 || m >= 10) {
                System.out.println("Invalid size");
                return;
            }

            int[][] A = new int[m][m];
            int maxWidth = 1;

            System.out.println("Enter " + (m * m) + " elements of the matrix:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < m; j++) {
                    A[i][j] = readInt(sc);
                    int len = String.valueOf(A[i][j]).length();
                    if (len > maxWidth) {
                        maxWidth = len;
                    }
                }
            }

            int colWidth = maxWidth + 2;

            System.out.println("\nOriginal Matrix:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.printf("%" + colWidth + "d", A[i][j]);
                }
                System.out.println();
            }

            System.out.println("\nUpper Triangle (including diagonal):");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < m; j++) {
                    if (j >= i) {
                        System.out.printf("%" + colWidth + "d", A[i][j]);
                    } else {
                        System.out.printf("%" + colWidth + "s", "");
                    }
                }
                System.out.println();
            }

            System.out.println("\nLower Triangle (below diagonal):");
        for (int i = 1; i < m; i++) {
            for (int j = 0; j < i; j++) {
                System.out.printf("%" + colWidth + "d", A[i][j]);
            }
            System.out.println();
        }
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}