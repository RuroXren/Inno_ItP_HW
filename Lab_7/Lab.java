package Lab_7;

public class Lab {
    public static void main(String[] args) {
        first(args);
    }

    public static void first(String[] args) {
        int a = Integer.parseInt(args[0]);
        char op = args[1].charAt(0);
        int b = Integer.parseInt(args[2]);

        double result = Calculator.calculate(a, op, b);

        System.out.println(result);
    }
}

class Calculator {
    public static double calculate(int a, char op, int b) {
        if (op == '+') {
            return a + b;
        } else if (op == '-') {
            return a - b;
        } else if (op == '*') {
            return a * b;
        } else if (op == '/') {
            if (b == 0) {
                return -1;
            } else {
                return (double) a / b;
            }
        }
        return 0;
    }
}