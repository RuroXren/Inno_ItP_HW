package Lab_9;

abstract class Animal {
    String name;
    double height;
    double weight;
    String color;

    Animal(String n, double h, double w, String c) {
        name = n;
        height = h;
        weight = w;
        color = c;
    }

    void eat() {
        System.out.println(name + " eat");
    }
    void sleep() {
        System.out.println(name + " sleep");
    }

    abstract void makeSound();
}

class Cow extends Animal {
    Cow(String n, double h, double w, String c) {
        super(n, h, w, c);
    }

    void makeSound() {
        System.out.println(name + ": Moo");
    }
}

class Cat extends Animal {
    Cat(String n, double h, double w, String c) {
        super(n, h, w, c);
    }

    void makeSound() {
        System.out.println(name + ": Meow");
    }
}

class Dog extends Animal {
    Dog(String n, double h, double w, String c) {
        super(n, h, w, c);
    }

    void makeSound() {
        System.out.println(name + ": Woof");
    }
}

public class Lab {
    public static void main(String[] args) {
        Animal[] anim = {
            new Cow("Корова", 1.5, 5.0, "White"),
            new Cat("Кошка", 0.2, 0.2, "Gray"),
            new Dog("Собака", 0.5, 0.4, "Brown")
        };

        for (Animal a : anim) {
            a.eat();
            a.sleep();
            a.makeSound();
        }
    }
}