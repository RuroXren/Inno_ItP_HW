import java.util.Scanner;

public class Lab6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Fahrenheit:");
        double f = Double.parseDouble(s.next());
        double c = (f - 32) * 5 / 9;
        System.out.println(c);
    }
}