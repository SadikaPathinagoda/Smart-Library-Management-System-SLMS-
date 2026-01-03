package slms.model;

public class Book {

    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;

    private BookState state;
    private String availabilityStatus;

    public Book(String bookId, String title, String author, String category, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.state = new AvailableState(); // default
        this.availabilityStatus = "Available";
    }
    
        public BookState getState() {
        return state;
    }

    public void setState(BookState state) {
        this.state = state;
    }

    public void borrow() {
        state.borrow(this);
    }

    public void returnBook() {
        state.returnBook(this);
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public String getAvailabilityStatus() {
    return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    private int timesBorrowed;

    public int getTimesBorrowed() {
        return timesBorrowed;
    }

    public void increaseTimesBorrowed() {
        timesBorrowed = timesBorrowed + 1;
    }

}
