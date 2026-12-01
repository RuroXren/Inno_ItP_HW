package Lab_13;

import java.util.HashSet;
import java.util.Set;

class Animal {
    protected String nickname;

    Animal(String nickname) {
        this.nickname = nickname;
    }

    String getNickname() {
        return nickname;
    }

    void voice() {
        System.out.println(nickname + " makes a sound");
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Animal other = (Animal) o;
        return nickname.equals(other.nickname);
    }

    public int hashCode() {
        return nickname.hashCode();
    }

    public String toString() {
        return getClass().getSimpleName() + " " + nickname;
    }
}

class Cat extends Animal {
    private int purLoudness;

    Cat(String nickname, int purLoudness) {
        super(nickname);
        this.purLoudness = purLoudness;
    }

    void voice() {
        System.out.println(nickname + " says Meow, pur loudness " + purLoudness);
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        return purLoudness == ((Cat) o).purLoudness;
    }

    public int hashCode() {
        return nickname.hashCode() * 31 + purLoudness;
    }
}

class Dog extends Animal {
    private int barkingLoudness;

    Dog(String nickname, int barkingLoudness) {
        super(nickname);
        this.barkingLoudness = barkingLoudness;
    }

    void voice() {
        System.out.println(nickname + " says Woof, barking loudness " + barkingLoudness);
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        return barkingLoudness == ((Dog) o).barkingLoudness;
    }

    public int hashCode() {
        return nickname.hashCode() * 31 + barkingLoudness;
    }
}

public class Lab2 {
    static void displayAnimals(Set<? extends Animal> animals) {
        for (Animal a : animals) {
            System.out.println(a);
        }
    }

    static void makeTalk(Set<? extends Animal> animals) {
        for (Animal a : animals) {
            a.voice();
        }
    }

    static <T extends Animal> void addAnimals(Set<? super T> animals, T animal) {
        animals.add(animal);
    }

    public static void main(String[] args) {
        Set<Animal> animals = new HashSet<Animal>();
        Set<Cat> cats = new HashSet<Cat>();
        Set<Dog> dogs = new HashSet<Dog>();

        cats.add(new Cat("Murka", 5));
        cats.add(new Cat("Murka", 5));
        cats.add(new Cat("Barsik", 7));
        dogs.add(new Dog("Rex", 8));
        dogs.add(new Dog("Sharik", 3));
        animals.add(new Animal("Unknown"));

        addAnimals(animals, new Cat("Vasya", 2));
        addAnimals(animals, new Dog("Bobik", 6));
        addAnimals(cats, new Cat("Tom", 4));

        displayAnimals(cats);
        makeTalk(cats);
        displayAnimals(dogs);
        makeTalk(dogs);
        displayAnimals(animals);
        makeTalk(animals);
        System.out.println("cats size = " + cats.size());
    }
}