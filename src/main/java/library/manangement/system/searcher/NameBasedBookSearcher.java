package library.manangement.system.searcher;

import library.manangement.system.book.BookCopy;
import library.manangement.system.dataaccessor.DBAccessor;
import library.manangement.system.dataaccessor.ResultConverter;
import library.manangement.system.dataaccessor.Results;

import java.util.List;

public class NameBasedBookSearcher implements BookSearcher {
    private final String bookName;
    private final DBAccessor dbAccessor;

    public NameBasedBookSearcher(String bookName) {
        this.bookName = bookName;
        this.dbAccessor = new DBAccessor();
    }

    @Override
    public List<BookCopy> search() {
        Results results = dbAccessor.getBooksWithName(bookName);
        return ResultConverter.convertToBookCopies(results);
    }
}
