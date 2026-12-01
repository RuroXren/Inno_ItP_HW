package Lab_9;

class Shape {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    double area() {
        return 0;
    }

    double perimeter() {
        return 0;
    }

    void print() {
        System.out.println(name + " area = " + area() + " perimeter = " + perimeter());
    }
}

class Ellipse extends Shape {
    protected double a;
    protected double b;

    Ellipse(double a, double b) {
        super("Ellipse");
        this.a = a;
        this.b = b;
    }

    double area() {
        return Math.PI * a * b;
    }

    double perimeter() {
        return Math.PI * (3 * (a + b) - Math.sqrt((3 * a + b) * (a + 3 * b)));
    }
}

class Circle extends Ellipse {
    Circle(double r) {
        super(r, r);
        name = "Circle";
    }

    double perimeter() {
        return 2 * Math.PI * a;
    }
}

class Rectangle extends Shape {
    protected double width;
    protected double height;

    Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }
}

class Square extends Rectangle {
    Square(double side) {
        super(side, side);
        name = "Square";
    }
}

class Triangle extends Shape {
    private double a;
    private double b;
    private double c;

    Triangle(double a, double b, double c) {
        super("Triangle");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    double perimeter() {
        return a + b + c;
    }

    double area() {
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

public class Lab2 {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[5];
        shapes[0] = new Circle(3);
        shapes[1] = new Rectangle(3, 4);
        shapes[2] = new Triangle(3, 4, 5);
        shapes[3] = new Square(4);
        shapes[4] = new Ellipse(3, 2);
        for (int i = 0; i < shapes.length; i++) {
            shapes[i].print();
        }
    }
}