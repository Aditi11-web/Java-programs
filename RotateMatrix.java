import java.util.Scanner;

public class RotateMatrix {

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static int[][] rotate90Clockwise(int[][] matrix, int m) {
        int[][] rotated = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                rotated[j][m - 1 - i] = matrix[i][j];
            }
        }
        return rotated;
    }

    public static int cornerSum(int[][] matrix, int m) {
        return matrix[0][0]
             + matrix[0][m - 1]
             + matrix[m - 1][0]
             + matrix[m - 1][m - 1];
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the order of the square matrix (between 3 and 9): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input");
                return;
            }

            int m = sc.nextInt();
            if (m <= 2 || m >= 10) {
                System.out.println("Invalid input");
                return;
            }

            int[][] matrix = new int[m][m];
            System.out.println("Enter " + (m * m) + " integer elements:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print("Element[" + i + "][" + j + "]: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid input. Please enter an integer.");
                        sc.next();
                        System.out.print("Element[" + i + "][" + j + "]: ");
                    }
                    matrix[i][j] = sc.nextInt();
                }
            }

            System.out.println("\nOriginal Matrix:");
            displayMatrix(matrix);

            int[][] rotated = rotate90Clockwise(matrix, m);
            System.out.println("\nMatrix after 90° Clockwise Rotation:");
            displayMatrix(rotated);

            int sum = cornerSum(rotated, m);
            System.out.println("\nSum of the four corners of the rotated matrix: " + sum);
        }
    }
}