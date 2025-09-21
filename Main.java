public class Main {
    public static void main(String[] args) {
        short[][] A = {
            {1,2,3},
            {4,5,6}
        };
        short[][] B = {
            {7,8},
            {9,10},
            {11,12}
        };
        Matrix multiplication = new Matrix(A, B);
        multiplication.printResult();
    }
}
