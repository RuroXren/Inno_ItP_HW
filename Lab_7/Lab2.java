package Lab_7;

class Author {
    private String name;
    private String email;
    private char gender;

    Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    String getName() {
        return name;
    }

    String getEmail() {
        return email;
    }

    char getGender() {
        return gender;
    }

    void setEmail(String email) {
        this.email = email;
    }

    public String toString() {
        return name + " " + email + " " + gender;
    }
}

class Book {
    private String name;
    private Author author;
    private double price;
    private int qty;

    Book(String name, Author author, double price, int qty) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qty = qty;
    }

    String getName() {
        return name;
    }

    Author getAuthor() {
        return author;
    }

    double getPrice() {
        return price;
    }

    int getQty() {
        return qty;
    }

    void setPrice(double price) {
        this.price = price;
    }

    void setQty(int qty) {
        this.qty = qty;
    }

    public String toString() {
        return name + " | " + author + " | price " + price + " | qty " + qty;
    }
}

class Library {
    private Book[] books;
    private int count;

    Library(int size) {
        books = new Book[size];
        count = 0;
    }

    void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full");
        }
    }

    void updatePrice(String name, double price) {
        for (int i = 0; i < count; i++) {
            if (books[i].getName().equals(name)) {
                books[i].setPrice(price);
            }
        }
    }

    void updateQty(String name, int qty) {
        for (int i = 0; i < count; i++) {
            if (books[i].getName().equals(name)) {
                books[i].setQty(qty);
            }
        }
    }

    void display() {
        for (int i = 0; i < count; i++) {
            System.out.println(books[i]);
        }
        System.out.println();
    }
}

public class Lab2 {
    public static void main(String[] args) {
        Library library = new Library(5);
        library.addBook(new Book("Java", new Author("Ivan", "ivan@mail.com", 'm'), 100, 3));
        library.addBook(new Book("C", new Author("Petr", "petr@mail.com", 'm'), 50, 2));
        library.display();
        library.updatePrice("Java", 120);
        library.updateQty("C", 10);
        library.display();
    }
}