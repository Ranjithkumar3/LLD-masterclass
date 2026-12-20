package library.manangement.system.searcher;

import java.util.List;

public class AuthorBasedBookSearcher implements BookSearcher {
    private List<String> authorNames;

    public AuthorBasedBookSearcher(List<String> authorNames) {
        this.authorNames = authorNames;
    }

    @Override
    public List<BookCopy> search() {
        return null;
    }
}
