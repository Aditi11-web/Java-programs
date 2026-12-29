import java.util.*;

public class MirrorImageMatrix {
    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static int[][] mirrorMatrix(int[][] original) {
        int m = original.length;
        int[][] mirrored = new int[m][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                mirrored[i][j] = original[i][m - 1 - j];
            }
        }
        return mirrored;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the order of the square matrix (between 3 and 19): ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int m = sc.nextInt();
        if (m <= 2 || m >= 20) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int[][] matrix = new int[m][m];
        System.out.println("Enter " + (m * m) + " integer elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Element[" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nOriginal Matrix:");
        displayMatrix(matrix);

        int[][] mirroredMatrix = mirrorMatrix(matrix);
        System.out.println("\nMirror Image Matrix:");
        displayMatrix(mirroredMatrix);

        sc.close();
    }
}