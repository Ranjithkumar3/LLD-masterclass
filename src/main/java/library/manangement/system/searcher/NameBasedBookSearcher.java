package library.manangement.system.searcher;

import java.util.List;

public class NameBasedBookSearcher implements BookSearcher {
    private String bookName;

    public NameBasedBookSearcher(String bookName) {
        this.bookName = bookName;
    }

    @Override
    public List<BookCopy> search() {
        return null;
    }
}
