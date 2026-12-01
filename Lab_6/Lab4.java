import java.util.Scanner;

public class Lab4 {
    public static int compare(String a, String b) {
        int i = 0;
        while (i < a.length() && i < b.length()) {
            if (a.charAt(i) != b.charAt(i)) {
                return a.charAt(i) - b.charAt(i);
            }
            i++;
        }
        return a.length() - b.length();
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        String b = s.nextLine();
        int r = compare(a, b);
        if (r < 0) {
            System.out.println(a + " is less than " + b);
        } else if (r > 0) {
            System.out.println(a + " is greater than " + b);
        } else {
            System.out.println("strings are equal");
        }
    }
}