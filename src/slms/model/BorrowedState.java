package slms.model;

public class BorrowedState implements BookState {

    public void borrow(Book book) {
        System.out.println("Book is already borrowed: " + book.getTitle());
    }

    public void returnBook(Book book) {
        System.out.println("Book returned: " + book.getTitle());
        book.setState(new AvailableState());
    }
}
