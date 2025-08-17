import java.util.Scanner;

class Book {
    int bookId;
    String bookTitle;
    int yearOfPublication;
    String authorName;
    String publisherName;
    int numberOfAvailableCopies;
    int totalCopies;

    // Method to set details
    public void setDetails(int bookId, String bookTitle, int yearOfPublication, String authorName, String publisherName, int totalCopies) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.yearOfPublication = yearOfPublication;
        this.authorName = authorName;
        this.publisherName = publisherName;
        this.totalCopies = totalCopies;
        this.numberOfAvailableCopies = totalCopies;
    }

    // Method to get details
    public void getDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + bookTitle);
        System.out.println("Year of Publication: " + yearOfPublication);
        System.out.println("Author: " + authorName);
        System.out.println("Publisher: " + publisherName);
        System.out.println("Total Copies: " + totalCopies);
        System.out.println("Available Copies: " + numberOfAvailableCopies);
    }

    // Method to issue a book
    public boolean issue() {
        if (numberOfAvailableCopies > 0) {
            numberOfAvailableCopies--;
            return true;
        } else {
            return false;
        }
    }

    // Method to return a book
    public void returnBook() {
        if (numberOfAvailableCopies < totalCopies) {
            numberOfAvailableCopies++;
        }
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book[] bookArray = new Book[5];
        for (int i = 0; i < bookArray.length; i++) {
            bookArray[i] = new Book();
        }

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Set Details");
            System.out.println("2. Get Details");
            System.out.println("3. Issue");
            System.out.println("4. Return");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();  // Consume newline
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Year of Publication: ");
                    int year = sc.nextInt();
                    sc.nextLine();  // Consume newline
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Publisher: ");
                    String publisher = sc.nextLine();
                    System.out.print("Enter Total Copies: ");
                    int count = sc.nextInt();
                    bookArray[id].setDetails(id, title, year, author, publisher, count);
                    break;
                case 2:
                    System.out.print("Enter Book ID to get details: ");
                    id = sc.nextInt();
                    bookArray[id].getDetails();
                    break;
                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    id = sc.nextInt();
                    if (bookArray[id].issue()) {
                        System.out.println("Book issued successfully.");
                    } else {
                        System.out.println("No available copies to issue.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    id = sc.nextInt();
                    bookArray[id].returnBook();
                    System.out.println("Book returned successfully.");
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
