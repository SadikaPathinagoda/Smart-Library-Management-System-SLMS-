package slms.model;

public class AvailableState implements BookState {

    public void borrow(Book book) {
        System.out.println("Book borrowed: " + book.getTitle());
        book.setState(new BorrowedState());
        book.setAvailabilityStatus("Borrowed");  
    }



    public void returnBook(Book book) {
        System.out.println("Book returned: " + book.getTitle());
        book.setState(new AvailableState());
        book.setAvailabilityStatus("Available"); 
    }

}
