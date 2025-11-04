public class FibonnaciUsingRec {
    static int a = 0, b = 1, c, n;

    public static void main(String[] args) {

        System.out.print(a + "," + b);
        // FibonnaciUsingRec f = new FibonnaciUsingRec();
        n = 10 -2;
        printseries(n);
    }

    static void printseries(int i) {
        if (i > 0) {
            c = a + b;
            System.out.print("," + c);
            a = b;
            b = c;
            printseries(i - 1);
        }
    }
}
