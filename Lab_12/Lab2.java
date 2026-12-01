package Lab_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        try (Scanner s = new Scanner(new File("numbers.txt"))) {
            String first = s.next();
            String second = s.next();
            int a = Integer.parseInt(first);
            int b = Integer.parseInt(second);
            System.out.println(a / b);
        } catch (FileNotFoundException e) {
            System.out.println("File numbers.txt not found");
        } catch (NoSuchElementException e) {
            System.out.println("File must contain two numbers");
        } catch (NumberFormatException e) {
            System.out.println("Values must be integers");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        }
    }
}