package Lab_10;
import java.util.ArrayList;


abstract class Creature {
    private String name = null;
    private boolean isAlive = false;

    public abstract void bear();
    public abstract void die();

    public void shoutName() {
        if (name != null) {
            System.out.println(name);
        } else {
            System.out.println("error message");
        }
    }

    public void set_name(String name) {
        this.name = name;
    }
    public String get_name() {
        return name;
    }
    public void set_alive(boolean alive) {
        isAlive = alive;
    }
}

class Alien extends Creature {
    @Override
    public void bear() {
        set_name("Alien");
        set_alive(true);
        System.out.println("The " + getClass().getSimpleName() + " " + get_name() + " was born");
    }

    @Override 
    public void die() {
        set_alive(false);
        System.out.println("The " + getClass().getSimpleName() + " " + get_name() + " has died");
    }
}

class Animal extends Creature {

    @Override
    public void bear() {}

    @Override
    public void die() {}
    
}

final class Human extends Animal {
    @Override
    public void bear() {
        set_name("Human");
        set_alive(true);
        System.out.println("The " + getClass().getSimpleName() + " " + get_name() + " was born");
    }

    @Override 
    public void die() {
        set_alive(false);
        System.out.println("The " + getClass().getSimpleName() + " " + get_name() + " has died");
    }
}

final class Dog extends Animal{
    @Override
    public void bear() {
        set_name("Dog");
        set_alive(true);
        System.out.println("The " + getClass().getSimpleName() + " " + get_name() + " was born");
    }

    @Override 
    public void die() {
        set_alive(false);
        System.out.println("The " + getClass().getSimpleName() + " " + get_name() + " has died");
    }

    public void bark() {
        System.out.println("Bark");
    }
}

class AbstractClassDemonstation {
    public static void main(String[] args) {
        ArrayList<Creature> creat = new ArrayList<>();
        creat.add(new Alien());
        creat.add(new Human());
        creat.add(new Dog());

        for (Creature c : creat) {
            c.bear();
            c.shoutName();
            c.die();
            System.out.println(" ");
        }
    }
}

public class Lab2 {
    
}
