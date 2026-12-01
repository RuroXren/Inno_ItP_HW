import java.util.Scanner;

public class Lab8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("1 - from decimal");
        System.out.println("2 - from binary");
        System.out.println("3 - from hexadecimal");
        int choice = s.nextInt();
        if (choice == 1) {
            int n = s.nextInt();
            System.out.println(Integer.toBinaryString(n));
            System.out.println(Integer.toHexString(n));
        } else if (choice == 2) {
            int n = Integer.parseInt(s.next(), 2);
            System.out.println(n);
            System.out.println(Integer.toHexString(n));
        } else if (choice == 3) {
            int n = Integer.parseInt(s.next(), 16);
            System.out.println(n);
            System.out.println(Integer.toBinaryString(n));
        } else {
            System.out.println("Wrong choice");
        }
    }
}