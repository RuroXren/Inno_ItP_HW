
import java.util.HashMap;
import java.util.Map;

class Owner {
    private String name;
    private String surname;
    private int age;

    Owner(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public String toString() {
        return name + " " + surname + " " + age;
    }
}

class Animal {
    private int id;
    private String nickname;
    private Owner owner;

    Animal(int id, String nickname, Owner owner) {
        this.id = id;
        this.nickname = nickname;
        this.owner = owner;
    }

    int getId() {
        return id;
    }

    String getNickname() {
        return nickname;
    }

    Owner getOwner() {
        return owner;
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
        return id == ((Animal) o).id;
    }

    public int hashCode() {
        return id;
    }

    public String toString() {
        return getClass().getSimpleName() + " id " + id + " " + nickname + " owner " + owner;
    }
}

class Cat extends Animal {
    private int purLoudness;

    Cat(int id, String nickname, Owner owner, int purLoudness) {
        super(id, nickname, owner);
        this.purLoudness = purLoudness;
    }

    void voice() {
        System.out.println(getNickname() + " says Meow, pur loudness " + purLoudness);
    }
}

class Snake extends Animal {
    private int venomDanger;

    Snake(int id, String nickname, Owner owner, int venomDanger) {
        super(id, nickname, owner);
        this.venomDanger = venomDanger;
    }

    void voice() {
        System.out.println(getNickname() + " says Sss, venom danger " + venomDanger);
    }
}

class Rabbit extends Animal {
    private int earLength;

    Rabbit(int id, String nickname, Owner owner, int earLength) {
        super(id, nickname, owner);
        this.earLength = earLength;
    }

    void voice() {
        System.out.println(getNickname() + " is silent, ear length " + earLength);
    }
}

class VeterinaryClinic {
    private Map<Integer, Animal> pets = new HashMap<Integer, Animal>();

    Map<Integer, Animal> getPets() {
        return pets;
    }

    void addPets(Map<Integer, ? extends Animal> newPets) {
        for (Map.Entry<Integer, ? extends Animal> entry : newPets.entrySet()) {
            if (pets.containsKey(entry.getKey())) {
                System.out.println("Id " + entry.getKey() + " already exists, pet was not added");
            } else {
                pets.put(entry.getKey(), entry.getValue());
                System.out.println("Added " + entry.getValue());
            }
        }
    }

    void displayPets(Map<Integer, ? extends Animal> pets) {
        for (Map.Entry<Integer, ? extends Animal> entry : pets.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
            entry.getValue().voice();
        }
    }
}

public class Lab3 {
    public static void main(String[] args) {
        Owner ivan = new Owner("Ivan", "Ivanov", 20);
        Owner petr = new Owner("Petr", "Petrov", 35);

        Map<Integer, Animal> first = new HashMap<Integer, Animal>();
        first.put(1, new Cat(1, "Murka", ivan, 5));
        first.put(2, new Snake(2, "Kaa", petr, 9));

        Map<Integer, Animal> second = new HashMap<Integer, Animal>();
        second.put(3, new Rabbit(3, "Bunny", ivan, 12));
        second.put(1, new Cat(1, "Tom", petr, 3));

        VeterinaryClinic clinic = new VeterinaryClinic();
        clinic.addPets(first);
        clinic.addPets(second);
        clinic.displayPets(clinic.getPets());
    }
}