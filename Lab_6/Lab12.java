import java.io.File;
import java.util.Scanner;

public class Lab12 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String path = s.nextLine();
        File f = new File(path);
        if (f.exists()) {
            System.out.println("Exists");
        } else {
            System.out.println("Does not exist");
        }
    }
}