import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Lab14 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Source file:");
        String from = input.nextLine();
        System.out.println("Target file:");
        String to = input.nextLine();
        Scanner file = new Scanner(new File(from));
        PrintWriter out = new PrintWriter(to);
        while (file.hasNextLine()) {
            out.println(file.nextLine());
        }
        file.close();
        out.close();
        System.out.println("Done");
    }
}