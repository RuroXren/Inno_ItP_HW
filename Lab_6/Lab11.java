import java.util.Scanner;

public class Lab11 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }
        for (int i = 0; i < n; i++) {
            boolean was = false;
            for (int k = 0; k < i; k++) {
                if (a[k] == a[i]) {
                    was = true;
                }
            }
            if (was) {
                continue;
            }
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    System.out.println(a[i]);
                    break;
                }
            }
        }
    }
}