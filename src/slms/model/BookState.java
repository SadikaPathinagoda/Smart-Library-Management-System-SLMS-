package slms.model;

public interface BookState {

    void borrow(Book book);

    void returnBook(Book book);
}
