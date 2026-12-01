package Lab_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Lab3 {
    static void divide() throws Exception {
        Exception error = new Exception("Division failed");
        try (Scanner s = new Scanner(new File("numbers.txt"))) {
            try {
                int a = Integer.parseInt(s.next());
                int b = Integer.parseInt(s.next());
                System.out.println(a / b);
            } catch (NumberFormatException e) {
                System.out.println("Values must be integers");
                error.addSuppressed(e);
            } catch (ArithmeticException e) {
                System.out.println("Division by zero");
                error.addSuppressed(e);
            } catch (NoSuchElementException e) {
                System.out.println("File must contain two numbers");
                error.addSuppressed(e);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File numbers.txt not found");
            error.addSuppressed(e);
        }
        if (error.getSuppressed().length > 0) {
            throw error;
        }
    }

    public static void main(String[] args) {
        try {
            divide();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("Suppressed: " + t);
            }
        }
    }
}