package smartlibrarymanagementsystem;

import java.util.Scanner;
import slms.model.*;
import slms.command.BorrowCommand;


public class smartlibrarymanagementsystem {

    public static void main(String[] args) {

        LibrarySystem system = new LibrarySystem();
        system.loadSampleData();
        Scanner scanner = new Scanner(System.in);

        int choice = -1;

        while (choice != 0) {

            System.out.println("==== Smart Library Menu ====");
            System.out.println("1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Add User");
            System.out.println("4. List Users");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Reserve Book");
            System.out.println("8. Calculate Fine");
            System.out.println("9. Send Test Notification");
            System.out.println("10. Overdue Users Report (Simple)");
            System.out.println("11. List Borrowed Books");
            System.out.println("12. Most Borrowed Books (Simple)");
            System.out.println("13. Update Book");   
            System.out.println("14. Delete Book");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear newline

            if (choice == 1) {
                System.out.print("Enter Book ID: ");
                String id = scanner.nextLine();

                System.out.print("Enter Title: ");
                String title = scanner.nextLine();

                System.out.print("Enter Author: ");
                String author = scanner.nextLine();

                System.out.print("Enter Category: ");
                String category = scanner.nextLine();

                System.out.print("Enter ISBN: ");
                String isbn = scanner.nextLine();

                Book book = new BookBuilder()
                    .withId(id)
                    .withTitle(title)
                    .withAuthor(author)
                    .withCategory(category)
                    .withIsbn(isbn)
                    .build();
                
                system.addBook(book);

            } else if (choice == 2) {
                system.listBooks();

            } else if (choice == 3) {
                System.out.print("Enter User ID: ");
                String userId = scanner.nextLine();

                System.out.print("Enter Name: ");
                String name = scanner.nextLine();

                System.out.print("Enter Email: ");
                String email = scanner.nextLine();

                System.out.print("Enter Contact No: ");
                String contact = scanner.nextLine();

                System.out.println("Select Membership Type: 1.Student  2.Faculty  3.Guest");
                int typeChoice = scanner.nextInt();
                scanner.nextLine(); // clear newline

                User user = null;

                if (typeChoice == 1) {
                    user = new StudentUser(userId, name, email, contact);
                } else if (typeChoice == 2) {
                    user = new FacultyUser(userId, name, email, contact);
                } else if (typeChoice == 3) {
                    user = new GuestUser(userId, name, email, contact);
                } else {
                    System.out.println("Invalid membership type. User not created.");
                }

                if (user != null) {
                    system.addUser(user);
                }

            } else if (choice == 4) {
                system.listUsers();

            } else if (choice == 5) {
                system.listBooks();
                System.out.print("Enter book number to borrow: ");
                int bNum = scanner.nextInt();
                scanner.nextLine();

                system.listUsers();
                System.out.print("Enter user number who borrows: ");
                int uNum = scanner.nextInt();
                scanner.nextLine();

                BorrowCommand borrowCommand = new BorrowCommand(system, bNum - 1, uNum - 1);
                borrowCommand.execute();
                
            } else if (choice == 6) {
                system.listBooks();
                System.out.print("Enter book number to return: ");
                int num = scanner.nextInt();
                scanner.nextLine();
                system.returnBook(num - 1);   // uses BookState inside Book

            } else if (choice == 7) {
                system.listBooks();
                System.out.print("Enter book number to reserve: ");
                int bNum = scanner.nextInt();
                scanner.nextLine();

                system.listUsers();
                System.out.print("Enter user number who reserves: ");
                int uNum = scanner.nextInt();
                scanner.nextLine();

                system.reserveBook(bNum - 1, uNum - 1);
                
            } else if (choice == 8) {
                system.listUsers();
                System.out.print("Enter user number: ");
                int userNum = scanner.nextInt();
                System.out.print("Enter days late: ");
                int daysLate = scanner.nextInt();
                scanner.nextLine();
                system.calculateFineForUser(userNum - 1, daysLate);
                
            } else if (choice == 9) {
                System.out.print("Enter message to send: ");
                String msg = scanner.nextLine();
                system.sendNotificationToAll(msg);
                
            } else if (choice == 10) {
                system.listUsersWithOverdue(1);
                
            } else if (choice == 11) {
                system.listBorrowedBooks();
                
            } else if (choice == 12) {
                system.reportMostBorrowedBooks();
                
            } else if (choice == 13) {
                system.listBooks();
                System.out.print("Enter book number to update: ");
                int num = scanner.nextInt();
                scanner.nextLine(); // clear newline

                System.out.print("Enter new Title: ");
                String newTitle = scanner.nextLine();

                System.out.print("Enter new Author: ");
                String newAuthor = scanner.nextLine();

                System.out.print("Enter new Category: ");
                String newCategory = scanner.nextLine();

                System.out.print("Enter new ISBN: ");
                String newIsbn = scanner.nextLine();

                system.updateBook(num - 1, newTitle, newAuthor, newCategory, newIsbn);
                
            } else if (choice == 14) {
                system.listBooks();
                System.out.print("Enter book number to delete: ");
                int num = scanner.nextInt();
                scanner.nextLine(); // clear newline

                system.deleteBook(num - 1);
                
            } else if (choice == 0) {
                System.out.println("Exiting Smart Library. Goodbye!");

            } else {
                System.out.println("Invalid choice. Try again.");
            }

            System.out.println();
        }

        scanner.close();
    }
}
