public class Main {
    public static void main(String[] args) {
        //Мій номер в списку групи - 9. Тому С5 = 4 (матричний добуток), С7 = 2 (short), C9 = 9(середнє арифметичне стовбців)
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
