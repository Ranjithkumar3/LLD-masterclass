package library.manangement.system.searcher;

import library.manangement.system.book.BookCopy;

import java.util.List;

public interface BookSearcher {
    List<BookCopy> search();
}
