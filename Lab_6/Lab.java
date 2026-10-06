import java.util.Scanner;

public class Lab {
    public static void main(String[] args) {
        first(args);
        second(args);
    }
    public static void first(String[] args) {
        int a = 5;
        int b = 10;

        a = a + b;
        b = a - b;
        a = a - b;
        System.out.print(a + " ");
        System.out.print(b + "\n");
    }
    public static void second(String[] args) {
        Scanner word = new Scanner(System.in);
        String w = word.next();
        for (int i = 0; i < w.length(); i++) {
            char e = w.charAt(i);
            int ascii = e;
            System.out.println(ascii);
        }
        word.close();
    }
    public static void third(String[] args) {
    }
}