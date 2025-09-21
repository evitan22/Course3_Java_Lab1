public class Matrix {
    //Мій номер в списку групи - 9. Тому С5 = 4 (матричний добуток), С7 = 2 (short), C9 = 9(середнє арифметичне стовбців)
    short[][] A;
    short[][] B;
    short[][] C;

    public Matrix(short[][] A, short[][] B) {
        if (A[0].length != B.length) {
            throw new IllegalArgumentException("Неможливо перемножити матрицi, бо число стовбцiв A не рiвне числу рядкiв B");
        }
        this.A = A;
        this.B = B;
        this.C = multiply();
    }

    private short[][] multiply() {
        int rows = A.length;
        int cols = B[0].length;
        int common = B.length;

        short[][] res = new short[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int sum = 0; 
                for (int k = 0; k < common; k++) {
                    sum += A[i][k] * B[k][j];
                }
                res[i][j] = (short) sum; 
            }
        }
        return res;
    }

    public double[] columnAverages() {
        int rows = C.length;
        int cols = C[0].length;
        double[] averages = new double[cols];

        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += C[i][j];
            }
            averages[j] = (double) sum / rows;
        }
        return averages;
    }

    public void printMatrix(short[][] matrix) {
        for (short[] row : matrix) {
            for (short val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public void printResult() {
        System.out.println("Матриця A:");
        printMatrix(A);
        System.out.println("Матриця B:");
        printMatrix(B);
        System.out.println("Матрица C:");
        printMatrix(C);

        System.out.println("Середнє значення елементiв кожного стовпчика матрицi C:");
        double[] averages = columnAverages();
        for (int j = 0; j < averages.length; j++) {
            System.out.printf("Стовбець %d: %.2f\n", j + 1, averages[j]);
        }
    }
}