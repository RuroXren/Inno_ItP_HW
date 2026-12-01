import java.io.File;
import java.util.Scanner;

public class Lab13 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String path = s.nextLine();
        File f = new File(path);
        if (!f.exists()) {
            System.out.println("Does not exist");
        } else if (f.isDirectory()) {
            System.out.println("Directory");
        } else if (f.isFile()) {
            System.out.println("File");
        }
    }
}