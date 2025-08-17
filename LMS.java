import java.util.ArrayList;
import java.util.Scanner;

class InvalidUserIDException extends Exception {
    public InvalidUserIDException(String message) {
        super(message);
    }
}

class Book {
    private String title;
    private String type;
    private int availableCopies;

    public Book(String title, String type) {
        this.title = title;
        this.type = type;
        this.availableCopies = 5; 
    }

    public String getTitle() { 
        return title; }
    public String getType() { 
        return type; }
    public int getAvailableCopies() {
         return availableCopies; }

    public void decrementCopies() {
        if (availableCopies > 0) availableCopies--;
    }

    public void incrementCopies() {
        availableCopies++;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Type: " + type + ", Available Copies: " + availableCopies;
    }
}


abstract class User {
    protected int userId;
    protected String name;
    protected String borrowedBook = "";
    protected String bookType = "";
    protected int issueMonthNum = 0;

    public User(int userId, String name) throws InvalidUserIDException {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() { 
        return userId; 
    }
    public String getName() { 
        return name;
     }
    public String getBorrowedBook() { 
        return borrowedBook;
     }

    public void issueBook(String title, String type, int issueMonthNum, Book book) {
        this.borrowedBook = title;
        this.bookType = type;
        this.issueMonthNum = issueMonthNum;
        book.decrementCopies();
    }

    public void returnBook(Book book, int returnMonthNum) {
        this.borrowedBook = "";
        this.bookType = "";
        this.issueMonthNum = 0;
        book.incrementCopies();
        calculateFine(returnMonthNum);
    }

    public abstract void calculateFine(int returnMonthNum);

    @Override
    public String toString() {
        return "UserId: " + userId + ", Name: " + name + ", Borrowed Book: " + borrowedBook + ", Book Type: " + bookType + ", Issue Month: " + issueMonthNum;
    }
}
class StudentUser extends User {
    private String studentRoll;

    public StudentUser(int userId, String name, String studentRoll) throws InvalidUserIDException {
        super(userId, name);
        if (userId % 2 != 0) {
            throw new InvalidUserIDException("Invalid userId for StudentUser: " + userId);
        }
        this.studentRoll = studentRoll;
    }

    @Override
    public void calculateFine(int returnMonthNum) {
        int gap = returnMonthNum - issueMonthNum;
        if (gap > 3) {
            int fineAmount = 2000 * gap;
            System.out.println("Fine for StudentUser " + name + ": " + fineAmount);
        } else {
            System.out.println("No fine for StudentUser " + name);
        }
    }
}

class FacultyUser extends User {
    private String empId;

    public FacultyUser(int userId, String name, String empId) throws InvalidUserIDException {
        super(userId, name);
        if (userId % 2 == 0) {
            throw new InvalidUserIDException("Invalid userId for FacultyUser: " + userId);
        }
        this.empId = empId;
    }

    @Override
    public void calculateFine(int returnMonthNum) {
        int gap = returnMonthNum - issueMonthNum;
        if (gap > 5) {
            int fineAmount = 5000 * gap;
            System.out.println("Fine for FacultyUser " + name + ": " + fineAmount);
        } else {
            System.out.println("No fine for FacultyUser " + name);
        }
    }
}

public class LMS {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Book> books = new ArrayList<>();

    public void initializeData() {
        books.add(new Book("Computer Organization", "Text"));
        books.add(new Book("Gemba Kaizen", "Non-text"));
        books.add(new Book("Let us C", "Text"));
        books.add(new Book("Operating Systems", "Text"));
        books.add(new Book("The Alchemist", "Non-text"));

        try {
            users.add(new StudentUser(0, "Priyanka", "S001"));
            users.add(new StudentUser(2, "Sonika", "S002"));
            users.add(new StudentUser(4, "Aryan", "S003"));
            users.add(new StudentUser(6, "Dev", "S004"));
            users.add(new StudentUser(8, "Reddy", "S005"));

            users.add(new FacultyUser(1, "Prof. Mansoor khan", "F001"));
            users.add(new FacultyUser(3, "Prof. Arijit Nath", "F002"));
            users.add(new FacultyUser(5, "Prof. sanjay Maoulik", "F003"));
            users.add(new FacultyUser(7, "Prof. Massiusdin", "F004"));
            users.add(new FacultyUser(9, "Prof.Farah Sultana", "F005"));
        } catch (InvalidUserIDException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayRecords() {
        System.out.println("Books:");
        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println("\nUsers:");
        for (User user : users) {
            System.out.println(user);
        }
    }

    public void addFacultyUser(int userId, String name, String empId) {
        try {
            FacultyUser facultyUser = new FacultyUser(userId, name, empId);
            users.add(facultyUser);
            System.out.println("Inserted Faculty User: " + facultyUser);
        } catch (InvalidUserIDException e) {
            System.out.println(e.getMessage());
        }
    }

    public void issueBook(int userId, String title, int issueMonthNum) {
        User user = getUserById(userId);
        Book book = getBookByTitle(title);

        if (user != null && book != null && book.getAvailableCopies() > 0) {
            user.issueBook(title, book.getType(), issueMonthNum, book);
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Unable to issue book. Either user or book not found, or no available copies.");
        }
    }

    public void returnBook(int userId, String title, int returnMonthNum) {
        User user = getUserById(userId);
        Book book = getBookByTitle(title);

        if (user != null && book != null) {
            user.returnBook(book, returnMonthNum);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Unable to return book. Either user or book not found.");
        }
    }

    private User getUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    private Book getBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        LMS lms = new LMS();
        lms.initializeData();

        lms.displayRecords();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter new Faculty User (userId, name,empID): ");
        int userId = scanner.nextInt();
        scanner.nextLine();
        String name = scanner.nextLine();
        String empId = scanner.nextLine();
        lms.addFacultyUser(userId, name, empId);
        System.out.print("\nEnter User ID to issue book: ");
        int issueUserId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Book Title to issue: ");
        String issueTitle = scanner.nextLine();
        System.out.print("Enter Issue Month (1-12): ");
        int issueMonthNum = scanner.nextInt();
        lms.issueBook(issueUserId, issueTitle, issueMonthNum);
        lms.displayRecords();
        System.out.print("\nEnter User ID to return book: ");
        int returnUserId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Book Title to return: ");
        String returnTitle = scanner.nextLine();
        System.out.print("Enter Return Month (1-12): ");
        int returnMonthNum = scanner.nextInt();
        lms.returnBook(returnUserId, returnTitle, returnMonthNum);
        lms.displayRecords();
        scanner.close();
    }
}

