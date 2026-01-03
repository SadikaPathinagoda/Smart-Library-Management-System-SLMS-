package slms.model;

public class FeaturedBookDecorator extends BookDecorator {

    public FeaturedBookDecorator(Book book) {
        super(book);
    }

    public String getLabel() {
        return "[FEATURED] " + book.getTitle();
    }
}
