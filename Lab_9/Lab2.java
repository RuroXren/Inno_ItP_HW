package Lab_9;

abstract class Shape {
    abstract double area();
    abstract double peri();
}

class Circle extends Shape {
    double r;

    Circle(double ra) {
        ra = r;
    }
    double pi = 3.14;
    double area() {
        return pi * r * r;
    }
    double peri() {
        return 2 * pi * r;
    }
}

public class Lab2 {
    
}
