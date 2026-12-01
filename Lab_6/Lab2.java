import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a character:");
        char c = s.next().charAt(0);
        int code = c;
        System.out.println(code);
    }
}