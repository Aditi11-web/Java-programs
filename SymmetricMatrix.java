import java.util.*;

public class SymmetricMatrix
{                                                   //beg of the class
    public static void displayMatrix(int[][] matrix)
    {                                               //beg of the method
        for (int[] row : matrix)
        {
            for (int value : row)
                System.out.print(value + " ");
            System.out.println();
        }
    }                                               //end of the method

    public static boolean isSymmetric(int[][] matrix, int m)
    {                                               //beg of the method
        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < m; j++)
            {
                if (matrix[i][j] != matrix[j][i])
                    return false;
            }
        }
        return true;
    }                                               //end of the method

    public static int leftDiagonalSum(int[][] matrix, int m)
    {                                               //beg of the method
        int sum = 0;
        for (int i = 0; i < m; i++)
            sum += matrix[i][i];
        return sum;
    }                                               //end of the method

    public static int rightDiagonalSum(int[][] matrix, int m)
    {                                               //beg of the method
        int sum = 0;
        for (int i = 0; i < m; i++)
            sum += matrix[i][m - 1 - i];
        return sum;
    }                                               //end of the method

    public static void main(String[] args)
    {                                               //beg of the method
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the order of the square matrix (between 3 and 9): ");
        int m = sc.nextInt();

        if (m <= 2 || m >= 10)
        {
            System.out.println("Invalid matrix size");
            sc.close();
            return;
        }

        int[][] matrix = new int[m][m];
        System.out.println("\nEnter " + (m * m) + " elements for the matrix:");
        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < m; j++)
            {
                System.out.print("Element[" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nOriginal Matrix:");
        displayMatrix(matrix);

        boolean symmetric = isSymmetric(matrix, m);
        System.out.println("The matrix is " + (symmetric ? "symmetric." : "not symmetric."));

        int leftSum = leftDiagonalSum(matrix, m);
        int rightSum = rightDiagonalSum(matrix, m);
        System.out.println("Sum of Left Diagonal: " + leftSum);
        System.out.println("Sum of Right Diagonal: " + rightSum);
        sc.close();
    }                                               //end of the method
}                                                   //end of the class