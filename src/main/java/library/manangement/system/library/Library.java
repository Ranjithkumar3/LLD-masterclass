package library.manangement.system.library;

import library.manangement.system.book.BookCopy;
import library.manangement.system.dataaccessor.DBAccessor;
import library.manangement.system.dataaccessor.ResultConverter;
import library.manangement.system.dataaccessor.Results;
import library.manangement.system.user.Member;

import java.util.List;


public class Library {
    private final DBAccessor dbAccessor;

    public Library(DBAccessor dbAccessor) {
        this.dbAccessor = dbAccessor;
    }

    public void addBook(BookCopy bookCopy) {
        if(bookCopy == null) {
            throw new IllegalArgumentException("Book copy can't be null");
        }

        dbAccessor.insertBookCopy(bookCopy);
    }

    public void deleteBook(BookCopy bookCopy) {
        if(bookCopy == null) {
            throw new IllegalArgumentException("Book copy can't be null");
        }

        if(dbAccessor.isCopyAvailable(bookCopy)) {
            dbAccessor.deleteBookCopy(bookCopy);
        }
    }

    public void blockMember(Member member) {

    }

    public void issueBook(BookCopy bookCopy, Member member) {

    }

    public void submitBook(BookCopy bookCopy, Member member) {

    }

    public Member getBorrower(BookCopy bookCopy) {
        Results results = dbAccessor.getBorrower(bookCopy);
        return ResultConverter.convertToMember(results);
    }

    public List<BookCopy> getBorrowedBooks(Member member) {
        Results results = dbAccessor.getBorrowedBooks(member);
        return ResultConverter.convertToBookCopies(results);
    }
}
