package Lab_11;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private String[] pages;

    Book(int id, String title, String[] pages) {
        this.id = id;
        this.title = title;
        this.pages = pages;
    }

    int getId() {
        return id;
    }

    String getTitle() {
        return title;
    }

    String[] getPages() {
        return pages;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<Book>();

    void addBook(Book book) {
        books.add(book);
    }

    Book findById(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                return books.get(i);
            }
        }
        return null;
    }

    ArrayList<Book> search(String title) {
        ArrayList<Book> result = new ArrayList<Book>();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().contains(title)) {
                result.add(books.get(i));
            }
        }
        return result;
    }
}

class User {
    private int id;
    private String name;
    private int membershipDays;

    User(int id, String name, int membershipDays) {
        this.id = id;
        this.name = name;
        this.membershipDays = membershipDays;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getMembershipDays() {
        return membershipDays;
    }

    void extendMembership(int days) {
        if (days > 0) {
            membershipDays = membershipDays + days;
        } else {
            System.out.println("Wrong number of days");
        }
    }
}

class UserManager {
    private ArrayList<User> users = new ArrayList<User>();
    private User activeUser;

    void addUser(User user) {
        users.add(user);
    }

    User findById(int id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                return users.get(i);
            }
        }
        return null;
    }

    void setActiveUser(User user) {
        activeUser = user;
    }

    User getActiveUser() {
        return activeUser;
    }
}

class Display {
    private User user;
    private Book book;
    private int page;

    void setUser(User user) {
        this.user = user;
    }

    void setBook(Book book) {
        this.book = book;
        this.page = 0;
    }

    void turnPage() {
        if (book == null) {
            System.out.println("No active book");
        } else if (page < book.getPages().length - 1) {
            page++;
        } else {
            System.out.println("This is the last page");
        }
    }

    void show() {
        if (user == null) {
            System.out.println("No active user");
            return;
        }
        System.out.println("User: " + user.getName());
        if (book == null) {
            System.out.println("No active book");
            return;
        }
        System.out.println("Book: " + book.getTitle() + " page " + (page + 1));
        System.out.println(book.getPages()[page]);
    }
}

class OnlineReaderSystem {
    private Library library = new Library();
    private UserManager userManager = new UserManager();
    private Display display = new Display();

    Library getLibrary() {
        return library;
    }

    UserManager getUserManager() {
        return userManager;
    }

    Display getDisplay() {
        return display;
    }

    void openBook(User user, Book book) {
        if (user.getMembershipDays() <= 0) {
            System.out.println("Membership expired");
            return;
        }
        userManager.setActiveUser(user);
        display.setUser(user);
        display.setBook(book);
        display.show();
    }
}

public class Lab6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        OnlineReaderSystem system = new OnlineReaderSystem();
        system.getLibrary()
                .addBook(new Book(1, "Java", new String[] { "Java page one", "Java page two", "Java page three" }));
        system.getLibrary().addBook(new Book(2, "Algorithms", new String[] { "Algorithms intro", "Sorting" }));
        int userId = 1;
        while (true) {
            System.out.println("1 - create user");
            System.out.println("2 - extend membership");
            System.out.println("3 - search book");
            System.out.println("4 - open book");
            System.out.println("5 - turn page");
            System.out.println("6 - display");
            System.out.println("0 - exit");
            int choice = s.nextInt();
            if (choice == 0) {
                break;
            } else if (choice == 1) {
                System.out.println("Name:");
                User user = new User(userId, s.next(), 30);
                userId++;
                system.getUserManager().addUser(user);
                System.out.println("Your id is " + user.getId());
            } else if (choice == 2) {
                System.out.println("User id:");
                User user = system.getUserManager().findById(s.nextInt());
                if (user == null) {
                    System.out.println("No such user");
                } else {
                    System.out.println("Days:");
                    user.extendMembership(s.nextInt());
                    System.out.println("Membership: " + user.getMembershipDays());
                }
            } else if (choice == 3) {
                System.out.println("Title:");
                ArrayList<Book> found = system.getLibrary().search(s.next());
                for (int i = 0; i < found.size(); i++) {
                    System.out.println(found.get(i).getId() + " " + found.get(i).getTitle());
                }
                if (found.size() == 0) {
                    System.out.println("Nothing found");
                }
            } else if (choice == 4) {
                System.out.println("User id:");
                User user = system.getUserManager().findById(s.nextInt());
                System.out.println("Book id:");
                Book book = system.getLibrary().findById(s.nextInt());
                if (user == null || book == null) {
                    System.out.println("Wrong user or book");
                } else {
                    system.openBook(user, book);
                }
            } else if (choice == 5) {
                system.getDisplay().turnPage();
            } else if (choice == 6) {
                system.getDisplay().show();
            } else {
                System.out.println("Wrong choice");
            }
        }
    }
}