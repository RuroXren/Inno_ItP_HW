package Lab_11;

import java.util.ArrayList;
import java.util.Scanner;

class Bill {
    private int id;
    private String name;
    private int amount;
    private boolean paid;

    Bill(int id, String name, int amount) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.paid = false;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getAmount() {
        return amount;
    }

    boolean isPaid() {
        return paid;
    }

    void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String toString() {
        return "Bill " + id + " " + name + " amount " + amount + " paid " + paid;
    }
}

class Patient {
    private int id;
    private String name;
    private Bill bill;

    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    Bill getBill() {
        return bill;
    }

    void setBill(Bill bill) {
        this.bill = bill;
    }

    void payBill() {
        if (bill == null) {
            System.out.println("No bill");
        } else if (bill.isPaid()) {
            System.out.println("Bill is already paid");
        } else {
            bill.setPaid(true);
            System.out.println(name + " paid " + bill.getAmount());
        }
    }

    public String toString() {
        return "Patient " + id + " " + name;
    }
}

class Receptionist {
    private String name;
    private ArrayList<Patient> appointments = new ArrayList<Patient>();

    Receptionist(String name) {
        this.name = name;
    }

    void giveAppointment(Patient patient) {
        appointments.add(patient);
        System.out.println(name + " gave appointment to " + patient.getName());
    }

    Bill generateBill(int id, String billName, int amount, Patient patient) {
        Bill bill = new Bill(id, billName, amount);
        patient.setBill(bill);
        System.out.println(name + " generated " + bill);
        return bill;
    }

    void showAppointments() {
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println(appointments.get(i));
        }
    }
}

class Doctor {
    private String name;
    private ArrayList<Patient> checked = new ArrayList<Patient>();

    Doctor(String name) {
        this.name = name;
    }

    void checkPatient(Patient patient) {
        checked.add(patient);
        System.out.println(name + " checked " + patient.getName());
    }

    void showChecked() {
        for (int i = 0; i < checked.size(); i++) {
            System.out.println(checked.get(i));
        }
    }
}

public class Lab2 {
    static Scanner s = new Scanner(System.in);
    static ArrayList<Patient> patients = new ArrayList<Patient>();
    static ArrayList<Bill> bills = new ArrayList<Bill>();

    static Patient findPatient(int id) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == id) {
                return patients.get(i);
            }
        }
        return null;
    }

    static void showPatients() {
        for (int i = 0; i < patients.size(); i++) {
            System.out.println(patients.get(i));
        }
    }

    public static void main(String[] args) {
        Receptionist receptionist = new Receptionist("Anna");
        Doctor doctor = new Doctor("Ivan");
        int patientId = 1;
        int billId = 1;
        while (true) {
            System.out.println("1 - patient");
            System.out.println("2 - receptionist");
            System.out.println("3 - doctor");
            System.out.println("0 - exit");
            int choice = s.nextInt();
            if (choice == 0) {
                break;
            }
            if (choice == 1) {
                System.out.println("Your id:");
                Patient p = findPatient(s.nextInt());
                if (p == null) {
                    System.out.println("No such patient");
                    continue;
                }
                System.out.println("1 - show bill");
                System.out.println("2 - pay bill");
                int c = s.nextInt();
                if (c == 1) {
                    if (p.getBill() == null) {
                        System.out.println("No bill");
                    } else {
                        System.out.println(p.getBill());
                    }
                } else if (c == 2) {
                    p.payBill();
                } else {
                    System.out.println("Wrong choice");
                }
            } else if (choice == 2) {
                System.out.println("1 - add patient");
                System.out.println("2 - give appointment");
                System.out.println("3 - generate bill");
                System.out.println("4 - show appointments");
                System.out.println("5 - show bills");
                int c = s.nextInt();
                if (c == 1) {
                    System.out.println("Name:");
                    Patient p = new Patient(patientId, s.next());
                    patientId++;
                    patients.add(p);
                    System.out.println(p);
                } else if (c == 2) {
                    showPatients();
                    System.out.println("Patient id:");
                    Patient p = findPatient(s.nextInt());
                    if (p == null) {
                        System.out.println("No such patient");
                    } else {
                        receptionist.giveAppointment(p);
                    }
                } else if (c == 3) {
                    showPatients();
                    System.out.println("Patient id:");
                    Patient p = findPatient(s.nextInt());
                    if (p == null) {
                        System.out.println("No such patient");
                    } else {
                        System.out.println("Bill name:");
                        String name = s.next();
                        System.out.println("Amount:");
                        int amount = s.nextInt();
                        bills.add(receptionist.generateBill(billId, name, amount, p));
                        billId++;
                    }
                } else if (c == 4) {
                    receptionist.showAppointments();
                } else if (c == 5) {
                    for (int i = 0; i < bills.size(); i++) {
                        System.out.println(bills.get(i));
                    }
                } else {
                    System.out.println("Wrong choice");
                }
            } else if (choice == 3) {
                System.out.println("1 - check patient");
                System.out.println("2 - show checked patients");
                int c = s.nextInt();
                if (c == 1) {
                    showPatients();
                    System.out.println("Patient id:");
                    Patient p = findPatient(s.nextInt());
                    if (p == null) {
                        System.out.println("No such patient");
                    } else {
                        doctor.checkPatient(p);
                    }
                } else if (c == 2) {
                    doctor.showChecked();
                } else {
                    System.out.println("Wrong choice");
                }
            } else {
                System.out.println("Wrong choice");
            }
        }
    }
}