package Lab_7;

import java.util.Scanner;

class Calculator {
    double add(int a, int b) {
        return a + b;
    }

    double subtract(int a, int b) {
        return a - b;
    }

    double multiply(int a, int b) {
        return a * b;
    }

    double divide(int a, int b) {
        if (b == 0) {
            return -1;
        }
        return (double) a / b;
    }

    double calculate(int a, String operation, int b) {
        if (operation.equals("+")) {
            return add(a, b);
        }
        if (operation.equals("-")) {
            return subtract(a, b);
        }
        if (operation.equals("*")) {
            return multiply(a, b);
        }
        if (operation.equals("/")) {
            return divide(a, b);
        }
        System.out.println("Wrong operation");
        return -1;
    }
}

public class Lab {
    public static void main(String[] args) {
        int a;
        int b;
        String operation;
        if (args.length == 3) {
            a = Integer.parseInt(args[0]);
            operation = args[1];
            b = Integer.parseInt(args[2]);
        } else {
            Scanner s = new Scanner(System.in);
            a = s.nextInt();
            operation = s.next();
            b = s.nextInt();
        }
        if (a < 0 || b < 0) {
            System.out.println("Only positive numbers");
            return;
        }
        Calculator calculator = new Calculator();
        System.out.println(calculator.calculate(a, operation, b));
    }
}