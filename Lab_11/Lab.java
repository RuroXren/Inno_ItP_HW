package Lab_11;

import java.util.Scanner;

enum Drinks {
    DOBRI_COLA("Dobri Cola", 2.5),
    DOBRI_LIME("Dobri Lime", 3),
    DOBRI_APELSIN("Dobri Apelsin", 4.5);

    private String name;
    private double price;

    Drinks(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

enum Money {
    ONE(1), TWO(2), FIVE(5), TEN(10), TWENTY(20), FIFTY(50), HUNDRED(100);

    private int denomination;

    Money(int denomination) {
        this.denomination = denomination;
    }

    public int getDenomination() {
        return denomination;
    }
}

class VendingMachine {
    private double inserted;

    void showMenu() {
        for (int i = 0; i < Drinks.values().length; i++) {
            Drinks d = Drinks.values()[i];
            System.out.println((i + 1) + ". " + d.getName() + " - " + d.getPrice());
        }
    }

    void insertMoney(int money) {
        boolean correct = false;
        for (int i = 0; i < Money.values().length; i++) {
            if (Money.values()[i].getDenomination() == money) {
                correct = true;
            }
        }
        if (!correct) {
            System.out.println("Only banknotes 1, 2, 5, 10, 20, 50, 100");
            return;
        }
        inserted = inserted + money;
        System.out.println("Inserted: " + inserted);
    }

    void buy(int number) {
        if (number < 1 || number > Drinks.values().length) {
            System.out.println("Wrong drink number");
            return;
        }
        Drinks drink = Drinks.values()[number - 1];
        if (inserted < drink.getPrice()) {
            System.out.println("Not enough money, need " + (drink.getPrice() - inserted) + " more");
            return;
        }
        inserted = inserted - drink.getPrice();
        System.out.println("You bought " + drink.getName());
        returnMoney();
    }

    void returnMoney() {
        double change = inserted;
        inserted = 0;
        if (change <= 0) {
            System.out.println("No money to return");
            return;
        }
        System.out.println("Your change:");
        while (change >= 1) {
            Money note = Money.values()[0];
            for (int i = 0; i < Money.values().length; i++) {
                if (Money.values()[i].getDenomination() <= change) {
                    note = Money.values()[i];
                }
            }
            System.out.println(note.getDenomination());
            change = change - note.getDenomination();
        }
        if (change > 0) {
            System.out.println("Sorry, cannot return " + change);
        }
    }
}

public class Lab {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        VendingMachine machine = new VendingMachine();
        machine.showMenu();
        while (true) {
            System.out.println("1 - menu");
            System.out.println("2 - insert money");
            System.out.println("3 - buy drink");
            System.out.println("4 - return money");
            System.out.println("0 - exit");
            int choice = s.nextInt();
            if (choice == 0) {
                machine.returnMoney();
                break;
            } else if (choice == 1) {
                machine.showMenu();
            } else if (choice == 2) {
                machine.insertMoney(s.nextInt());
            } else if (choice == 3) {
                machine.buy(s.nextInt());
            } else if (choice == 4) {
                machine.returnMoney();
            } else {
                System.out.println("Wrong choice");
            }
        }
    }
}