import java.util.Scanner;

public class Lab10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }
        int value = s.nextInt();
        int pos = s.nextInt();
        if (pos < 0 || pos > n) {
            System.out.println("Wrong position");
            return;
        }
        int[] b = new int[n + 1];
        for (int i = 0; i < pos; i++) {
            b[i] = a[i];
        }
        b[pos] = value;
        for (int i = pos; i < n; i++) {
            b[i + 1] = a[i];
        }
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();
    }
}