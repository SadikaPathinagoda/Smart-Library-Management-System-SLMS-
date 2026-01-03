package slms.command;

import slms.model.LibrarySystem;

public class BorrowCommand implements Command {

    private LibrarySystem system;
    private int bookIndex;
    private int userIndex;

    public BorrowCommand(LibrarySystem system, int bookIndex, int userIndex) {
        this.system = system;
        this.bookIndex = bookIndex;
        this.userIndex = userIndex;
    }

    public void execute() {
        system.borrowBook(bookIndex, userIndex);  // TWO arguments
    }
}
