package Lab_10;

import java.util.ArrayList;

abstract class Creature {
    protected String name;

    abstract void bear(String name);

    abstract void die();

    void shoutName() {
        if (name != null) {
            System.out.println(name);
        } else {
            System.out.println("Error: name is null");
        }
    }
}

class Human extends Creature {
    void bear(String name) {
        this.name = name;
        System.out.println("The Human " + name + " was born");
    }

    void die() {
        System.out.println("The Human " + name + " has died");
    }
}

class Dog extends Creature {
    void bear(String name) {
        this.name = name;
        System.out.println("The Dog " + name + " was born");
    }

    void die() {
        System.out.println("The Dog " + name + " has died");
    }

    void bark() {
        System.out.println(name + " barks");
    }
}

class Alien extends Creature {
    void bear(String name) {
        this.name = name;
        System.out.println("The Alien " + name + " was born");
    }

    void die() {
        System.out.println("The Alien " + name + " has died");
    }
}

public class Lab {
    public static void main(String[] args) {
        ArrayList<Creature> creatures = new ArrayList<Creature>();
        creatures.add(new Human());
        creatures.add(new Dog());
        creatures.add(new Alien());
        String[] names = { "Ivan", "Rex", "Zorg" };
        for (int i = 0; i < creatures.size(); i++) {
            creatures.get(i).shoutName();
            creatures.get(i).bear(names[i]);
            creatures.get(i).shoutName();
            creatures.get(i).die();
        }
    }
}