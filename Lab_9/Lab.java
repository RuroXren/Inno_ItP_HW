package Lab_9;

class Animal {
    protected String name;
    protected double height;
    protected double weight;
    protected String color;

    Animal(String name, double height, double weight, String color) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.color = color;
    }

    void eat() {
        System.out.println(name + " is eating");
    }

    void sleep() {
        System.out.println(name + " is sleeping");
    }

    void makeSound() {
        System.out.println(name + " makes a sound");
    }

    void info() {
        System.out.println(name + " height " + height + " weight " + weight + " color " + color);
    }
}

class Cow extends Animal {
    Cow(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }

    void eat() {
        System.out.println(name + " is eating grass");
    }

    void makeSound() {
        System.out.println(name + " says Moo");
    }
}

class Cat extends Animal {
    Cat(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }

    void eat() {
        System.out.println(name + " is eating fish");
    }

    void makeSound() {
        System.out.println(name + " says Meow");
    }
}

class Dog extends Animal {
    Dog(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }

    void eat() {
        System.out.println(name + " is eating meat");
    }

    void makeSound() {
        System.out.println(name + " says Woof");
    }
}

public class Lab {
    public static void main(String[] args) {
        Animal[] animals = new Animal[3];
        animals[0] = new Cow("Burenka", 150, 500, "brown");
        animals[1] = new Cat("Murka", 25, 4, "grey");
        animals[2] = new Dog("Rex", 60, 20, "black");
        for (int i = 0; i < animals.length; i++) {
            animals[i].info();
            animals[i].eat();
            animals[i].sleep();
            animals[i].makeSound();
            System.out.println();
        }
    }
}