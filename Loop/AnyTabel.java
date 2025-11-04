import java.util.Scanner;

public class AnyTabel {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any tabel");
        int tabel = s.nextInt();
        // int result;
        for (int i = 1; i <= 10; i++) {
            // result = i * tabel;
            System.out.println(i + "*" + tabel + "=" + tabel * i);
        }
    }
}
