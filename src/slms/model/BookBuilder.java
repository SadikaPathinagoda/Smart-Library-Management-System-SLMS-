package slms.model;

public class BookBuilder {

    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;

    public BookBuilder withId(String bookId) {
        this.bookId = bookId;
        return this;
    }

    public BookBuilder withTitle(String title) {
        this.title = title;
        return this;
    }

    public BookBuilder withAuthor(String author) {
        this.author = author;
        return this;
    }

    public BookBuilder withCategory(String category) {
        this.category = category;
        return this;
    }

    public BookBuilder withIsbn(String isbn) {
        this.isbn = isbn;
        return this;
    }

    public Book build() {
        return new Book(bookId, title, author, category, isbn);
    }
}
