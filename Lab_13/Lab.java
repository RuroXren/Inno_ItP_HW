package Lab_13;

import java.util.ArrayList;

class Book {
    private String title;
    private String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    String getAuthor() {
        return author;
    }

    public String toString() {
        return "Book " + title + " " + author;
    }
}

class Video {
    private String title;
    private int minutes;

    Video(String title, int minutes) {
        this.title = title;
        this.minutes = minutes;
    }

    public String toString() {
        return "Video " + title + " " + minutes + " min";
    }
}

class Newspaper {
    private String title;
    private String date;

    Newspaper(String title, String date) {
        this.title = title;
        this.date = date;
    }

    public String toString() {
        return "Newspaper " + title + " " + date;
    }
}

class Library<T> {
    private ArrayList<T> items = new ArrayList<T>();

    void add(T item) {
        items.add(item);
    }

    T get(int index) {
        return items.get(index);
    }

    int size() {
        return items.size();
    }

    void display() {
        for (int i = 0; i < items.size(); i++) {
            System.out.println(items.get(i));
        }
    }
}

public class Lab {
    public static void main(String[] args) {
        Library<Book> books = new Library<Book>();
        books.add(new Book("Java", "Ivan"));
        books.add(new Book("C", "Petr"));
        books.display();
        System.out.println(books.get(0).getAuthor());

        Library<Video> videos = new Library<Video>();
        videos.add(new Video("Lecture", 90));
        videos.display();

        Library<Newspaper> newspapers = new Library<Newspaper>();
        newspapers.add(new Newspaper("Times", "01.12.2026"));
        newspapers.display();
    }
}