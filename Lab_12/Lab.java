package Lab_12;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Lab {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Input file:");
        String from = s.nextLine();
        System.out.println("Output file:");
        String to = s.nextLine();
        File input = new File(from);
        if (!input.exists()) {
            System.out.println("Input file does not exist");
            return;
        }
        try (FileInputStream in = new FileInputStream(from);
                FileOutputStream out = new FileOutputStream(to)) {
            byte[] buffer = new byte[2048];
            int length;
            while ((length = in.read(buffer)) != -1) {
                out.write(buffer, 0, length);
            }
            System.out.println("Copied");
        } catch (FileNotFoundException e) {
            System.out.println("No write permission for output file: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Read or write error: " + e.getMessage());
        }
    }
}