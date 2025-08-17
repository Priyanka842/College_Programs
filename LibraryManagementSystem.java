import java.util.Scanner;

class Book {
    int bookId;
    String bookTitle;
    int yearOfPublication;
    String authorName;
    String publisherName;
    int numberOfAvailableCopies;
    int totalCopies;

    public void setDetails(int bookId, String bookTitle, int yearOfPublication, String authorName, String publisherName, int totalCopies) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.yearOfPublication = yearOfPublication;
        this.authorName = authorName;
        this.publisherName = publisherName;
        this.totalCopies = totalCopies;
        this.numberOfAvailableCopies = totalCopies;
    }

       public void getDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + bookTitle);
        System.out.println("Year of Publication: " + yearOfPublication);
        System.out.println("Author: " + authorName);
        System.out.println("Publisher: " + publisherName);
        System.out.println("Total Copies: " + totalCopies);
        System.out.println("Available Copies: " + numberOfAvailableCopies);
    }

       public boolean issue() {
        if (numberOfAvailableCopies > 0) {
            numberOfAvailableCopies--;
            return true;
        } else {
            return false;
        }
    }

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
                    System.out.print("Enter Book ID (0-4): ");
                    int id = sc.nextInt();
                    if (id < 0 || id >= bookArray.length) {
                        System.out.println("Invalid Book ID. Please enter a value between 0 and " + (bookArray.length - 1));
                        break;
                    }
                    sc.nextLine();  
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Year of Publication: ");
                    int year = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Publisher: ");
                    String publisher = sc.nextLine();
                    System.out.print("Enter Total Copies: ");
                    int count = sc.nextInt();
                    bookArray[id].setDetails(id, title, year, author, publisher, count);
                    break;
                case 2:
                    System.out.print("Enter Book ID to get details (0-4): ");
                    id = sc.nextInt();
                    if (id < 0 || id >= bookArray.length) {
                        System.out.println("Invalid Book ID. Please enter a value between 0 and " + (bookArray.length - 1));
                        break;
                    }
                    bookArray[id].getDetails();
                    break;
                case 3:
                    System.out.print("Enter Book ID to issue (0-4): ");
                    id = sc.nextInt();
                    if (id < 0 || id >= bookArray.length) {
                        System.out.println("Invalid Book ID. Please enter a value between 0 and " + (bookArray.length - 1));
                        break;
                    }
                    if (bookArray[id].issue()) {
                        System.out.println("Book issued successfully.");
                    } else {
                        System.out.println("No available copies to issue.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Book ID to return (0-4): ");
                    id = sc.nextInt();
                    if (id < 0 || id >= bookArray.length) {
                        System.out.println("Invalid Book ID. Please enter a value between 0 and " + (bookArray.length - 1));
                        break;
                    }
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
