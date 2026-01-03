package slms.model;

public class BookDecorator {

    protected Book book;

    public BookDecorator(Book book) {
        this.book = book;
    }

    public String getLabel() {
        return book.getTitle();
    }

    public Book getInnerBook() {
        return book;
    }
}
