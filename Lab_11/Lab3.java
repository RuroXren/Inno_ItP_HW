package Lab_11;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Lab3 {
    static List<String> animals = new ArrayList<String>();
    static Scanner s = new Scanner(System.in);

    static void add(String animal) {
        animals.add(animal);
        System.out.println("Added");
    }

    static void remove(String animal) {
        if (animals.remove(animal)) {
            System.out.println("Removed");
        } else {
            System.out.println("Not found");
        }
    }

    static void update(int index, String animal) {
        if (index >= 0 && index < animals.size()) {
            animals.set(index, animal);
            System.out.println("Updated");
        } else {
            System.out.println("Wrong index");
        }
    }

    static void display() {
        for (int i = 0; i < animals.size(); i++) {
            System.out.println(i + " " + animals.get(i));
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("1 - add");
            System.out.println("2 - remove");
            System.out.println("3 - update");
            System.out.println("4 - display");
            System.out.println("0 - exit");
            int choice = s.nextInt();
            if (choice == 0) {
                break;
            } else if (choice == 1) {
                add(s.next());
            } else if (choice == 2) {
                remove(s.next());
            } else if (choice == 3) {
                int index = s.nextInt();
                String animal = s.next();
                update(index, animal);
            } else if (choice == 4) {
                display();
            } else {
                System.out.println("Wrong choice");
            }
        }
    }
}