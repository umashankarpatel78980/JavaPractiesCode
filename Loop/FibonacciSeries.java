public class FibonacciSeries {
    public static void main(String[] args) {
        int a = 0, b = 1;
        System.out.print(a + "," + b);
        int c, n = 10;
        for (int i = 1; i <= n-2; i++) {
            c = a + b;
            System.out.print("," + c);
            a = b;
            b = c;

        }
    }
}
