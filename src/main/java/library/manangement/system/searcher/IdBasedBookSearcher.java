package library.manangement.system.searcher;

import library.manangement.system.book.BookCopy;

import java.util.List;

public class IdBasedBookSearcher implements BookSearcher {
    private int bookId;

    public IdBasedBookSearcher(int bookId) {
        this.bookId = bookId;
    }

    @Override
    public List<BookCopy> search() {
        return null;
    }
}
