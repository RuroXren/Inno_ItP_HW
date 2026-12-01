package Lab_10;

interface Living {
    default void live() {
        System.out.println(getClass().getSimpleName() + " lives");
    }
}

interface Swimming {
    void swim();

    void stopSwimming();
}

interface Flying {
    void fly();

    void stopFlying();
}

class Duck implements Living, Swimming, Flying {
    private boolean swimming;
    private boolean flying;

    public void swim() {
        if (swimming) {
            System.out.println("Duck is already swimming");
        } else {
            swimming = true;
            System.out.println("Duck is swimming");
        }
    }

    public void stopSwimming() {
        if (swimming) {
            swimming = false;
            System.out.println("Duck stopped swimming");
        } else {
            System.out.println("Duck is not swimming");
        }
    }

    public void fly() {
        if (flying) {
            System.out.println("Duck is already flying");
        } else {
            flying = true;
            System.out.println("Duck is flying");
        }
    }

    public void stopFlying() {
        if (flying) {
            flying = false;
            System.out.println("Duck stopped flying");
        } else {
            System.out.println("Duck is not flying");
        }
    }
}

class Penguin implements Living, Swimming {
    private boolean swimming;

    public void swim() {
        if (swimming) {
            System.out.println("Penguin is already swimming");
        } else {
            swimming = true;
            System.out.println("Penguin is swimming");
        }
    }

    public void stopSwimming() {
        if (swimming) {
            swimming = false;
            System.out.println("Penguin stopped swimming");
        } else {
            System.out.println("Penguin is not swimming");
        }
    }
}

class Submarine implements Swimming {
    private boolean swimming;

    public void swim() {
        if (swimming) {
            System.out.println("Submarine is already swimming");
        } else {
            swimming = true;
            System.out.println("Submarine is swimming");
        }
    }

    public void stopSwimming() {
        if (swimming) {
            swimming = false;
            System.out.println("Submarine stopped swimming");
        } else {
            System.out.println("Submarine is not swimming");
        }
    }
}

public class Lab3 {
    public static void main(String[] args) {
        Living[] living = new Living[2];
        living[0] = new Duck();
        living[1] = new Penguin();
        for (int i = 0; i < living.length; i++) {
            living[i].live();
        }
        Duck duck = new Duck();
        duck.swim();
        duck.swim();
        duck.stopSwimming();
        duck.stopSwimming();
        duck.fly();
        duck.stopFlying();
        Penguin penguin = new Penguin();
        penguin.swim();
        penguin.stopSwimming();
        Submarine submarine = new Submarine();
        submarine.swim();
        submarine.stopSwimming();
    }
}