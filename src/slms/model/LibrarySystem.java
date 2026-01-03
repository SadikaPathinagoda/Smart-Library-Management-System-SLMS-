package slms.model;

import java.util.ArrayList;

public class LibrarySystem {

    private ArrayList<Book> books;
    private ArrayList<User> users;
    private NotificationService notificationService;

    public LibrarySystem() {
        books = new ArrayList<Book>();
        users = new ArrayList<User>();
        notificationService = new NotificationService();
        reservations = new ArrayList<Reservation>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addUser(User user) {
        users.add(user);
        notificationService.registerUser(user);   // register for notifications
        System.out.println("User added: " + user.getName());
    }

    public void listBooks() {
        System.out.println("=== Book List ===");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);

            String label = b.getTitle();
            if (i == 0) { // example: treat first book as featured
                FeaturedBookDecorator decorated = new FeaturedBookDecorator(b);
                label = decorated.getLabel();
            }

            System.out.println((i + 1) + ". " + b.getBookId() + " - " + label
                + " by " + b.getAuthor()
                + " | Status: " + b.getAvailabilityStatus());

        }
    }

    public void listUsers() {
        System.out.println("=== User List ===");
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            System.out.println((i + 1) + ". " + u.getUserId() + " - " + u.getName() + " (" + u.getMembershipType() + ")");
        }
    }

    public void borrowBook(int bookIndex, int userIndex) {
        if (bookIndex >= 0 && bookIndex < books.size()
                && userIndex >= 0 && userIndex < users.size()) {

            Book b = books.get(bookIndex);
            User u = users.get(userIndex);

            // Only allow if book is available
            if (b.getState() instanceof AvailableState) {

                // Do the borrow (State pattern)
                b.borrow();

                // Count how many times this book has been borrowed
                b.increaseTimesBorrowed();

                // Count how many books this user has borrowed in total
                u.increaseTotalBorrowedCount();

                System.out.println("Borrow success: " + u.getName()
                        + " borrowed " + b.getTitle());

            } else {
                System.out.println("Book is not available to borrow.");
            }
        } else {
            System.out.println("Invalid book or user number.");
        }
    }






    public void returnBook(int bookIndex) {
        if (bookIndex >= 0 && bookIndex < books.size()) {
            Book b = books.get(bookIndex);
            if (b.getState() instanceof BorrowedState) {   // only borrowed books
                b.returnBook();
                notifyReservationIfAny(b);
            } else {
                System.out.println("Book is not currently borrowed.");
            }
        } else {
            System.out.println("Invalid book number.");
        }
    }



    public void calculateFineForUser(int userIndex, int daysLate) {
    if (userIndex >= 0 && userIndex < users.size()) {
        User u = users.get(userIndex);
        FineStrategy strategy = u.getFineStrategy();
        if (strategy != null) {
            int fine = strategy.calculateFine(daysLate);
            System.out.println("Fine for " + u.getName() + " (" + u.getMembershipType() + "): " + fine);

            // NEW: mark as overdue if daysLate > 0
            if (daysLate > 0) {
                u.setHasOverdue(true);
            }

        } else {
            System.out.println("No fine strategy set for this user.");
        }
    } else {
        System.out.println("Invalid user number.");
    }
}


    public void sendNotificationToAll(String message) {
        notificationService.notifyUsers(message);
    }
    
    private ArrayList<Reservation> reservations;

    private class Reservation {
        private Book book;
        private User user;

        public Reservation(Book book, User user) {
            this.book = book;
            this.user = user;
        }

        public Book getBook() {
            return book;
        }

        public User getUser() {
            return user;
        }
    }
    
    public void reserveBook(int bookIndex, int userIndex) {
        if (bookIndex >= 0 && bookIndex < books.size()
                && userIndex >= 0 && userIndex < users.size()) {

            Book b = books.get(bookIndex);
            User u = users.get(userIndex);

            if (b.getState() instanceof BorrowedState) {   // only borrowed books
                Reservation r = new Reservation(b, u);
                reservations.add(r);
                System.out.println("Book reserved: " + b.getTitle() + " for " + u.getName());
            } else {
                System.out.println("Book is not borrowed, so it cannot be reserved.");
            }
        } else {
            System.out.println("Invalid book or user number.");
        }
    }


    private void notifyReservationIfAny(Book book) {
        for (int i = 0; i < reservations.size(); i++) {
            Reservation r = reservations.get(i);
            if (r.getBook() == book) {
                User u = r.getUser();
                String msg = "Your reserved book is now available: " + book.getTitle();
                u.update(msg);            // direct notification
                reservations.remove(i);   // remove this reservation
                break;
            }
        }
    }
    
    public void listUsersWithOverdue(int minDaysLate) {
            System.out.println("=== Users with Overdue Books (simple report) ===");
            for (int i = 0; i < users.size(); i++) {
                User u = users.get(i);
                System.out.println((i + 1) + ". " + u.getUserId() + " - " + u.getName());
            }
        }


    public void listBorrowedBooks() {
        System.out.println("=== Borrowed Books ===");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getState() instanceof BorrowedState) {
                System.out.println((i + 1) + ". " + b.getBookId() + " - " + b.getTitle());
            }
        }
    }
    
    public void reportMostBorrowedBooks() {
        System.out.println("=== Most Borrowed Books (Simple) ===");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            System.out.println((i + 1) + ". " + b.getTitle()
                    + " | Times Borrowed: " + b.getTimesBorrowed());
        }
    }


    public void loadSampleData() {
        // Sample books
        Book b1 = new Book("B001", "Java Basics", "John Doe", "Programming", "ISBN001");
        Book b2 = new Book("B002", "Object Oriented Design", "Grady Booch", "Programming", "ISBN002");
        Book b3 = new Book("B003", "Clean Code", "Robert C. Martin", "Programming", "ISBN003");

        addBook(b1);
        addBook(b2);
        addBook(b3);

        // Sample users
        User u1 = new StudentUser("U001", "Ali", "ali@example.com", "0711111111");
        User u2 = new FacultyUser("U002", "Sara", "sara@example.com", "0722222222");
        User u3 = new GuestUser("U003", "Kamal", "kamal@example.com", "0733333333");

        addUser(u1);
        addUser(u2);
        addUser(u3);

        System.out.println("Sample data loaded.");
    }
    
    public void updateBook(int bookIndex, String newTitle, String newAuthor, String newCategory, String newIsbn) {
        if (bookIndex >= 0 && bookIndex < books.size()) {
            Book b = books.get(bookIndex);
            b.setTitle(newTitle);
            b.setAuthor(newAuthor);
            b.setCategory(newCategory);
            b.setIsbn(newIsbn);
            System.out.println("Book updated: " + b.getBookId());
        } else {
            System.out.println("Invalid book number.");
        }
    }
    
    public void deleteBook(int bookIndex) {
        if (bookIndex >= 0 && bookIndex < books.size()) {
            Book removed = books.remove(bookIndex);  // removes by index
            System.out.println("Book removed: " + removed.getBookId() + " - " + removed.getTitle());
        } else {
            System.out.println("Invalid book number.");
        }
    }
    
    public void reportActiveBorrowers() {
        System.out.println("=== Active Borrowers (Simple) ===");
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            System.out.println((i + 1) + ". " + u.getName()
                    + " | Total Borrowed: " + u.getTotalBorrowedCount());
        }
    }

    public void reportOverdueUsers() {
        System.out.println("=== Overdue Users ===");
        boolean any = false;

        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.isHasOverdue()) {   // ONLY overdue users
                any = true;
                System.out.println((i + 1) + ". " + u.getUserId()
                        + " - " + u.getName()
                        + " (" + u.getMembershipType() + ")");
            }
        }

        if (!any) {
            System.out.println("No overdue users at the moment.");
        }
    }



}

