package homeworkAjaysir;

import java.util.Scanner;

abstract public class matrixGame {
    abstract void performOpretion();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the n value for row and column:");
        int n = sc.nextInt();
        int matrix1[][] = new int[n][n];
        int matrix2[][] = new int[n][n];
        System.out.println("enter first matrix value ");
        for (int i = 0; i < n; i++) {
            System.out.println("enter the value for row " + (i + 1) + " values :");
            for (int j = 0; j < n; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter second matrix value ");
        for (int i = 0; i < n; i++) {
            System.out.println("enter the matrix value for row " + (i + 1) + " values :");
            for (int j = 0; j < n; j++) {
                matrix2[i][j] = sc.nextInt();
            }

        }
        matrixAddition m = new matrixAddition(n, matrix1, matrix2);
        m.performOpretion();
    }
}

class matrixAddition extends matrixGame {
    private int n;
    private int matrix1[][];
    private int matrix2[][];
    private int matrix3[][];

    matrixAddition(int n, int matrix1[][], int matrix2[][]) {
        this.n = n;
        this.matrix1 = matrix1;
        this.matrix2 = matrix2;
        this.matrix3 = new int[n][n];
    }

    public void performOpretion() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix3[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(matrix3[i][j] + " ");
            }
            System.out.println();
        }

    }

}