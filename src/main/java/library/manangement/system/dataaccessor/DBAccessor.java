package library.manangement.system.dataaccessor;

import library.manangement.system.book.BookCopy;

import java.util.List;

public class DBAccessor {
    public Results getBooksWithName(String bookName) {

    }

    public Results getBooksWithAuthorName(List<String> authors) {

    }

    public Results getMembersWithName(String memberName) {

    }

    public void insertBookCopy(BookCopy bookCopy) {

    }


    public void deleteBookCopy(BookCopy bookCopy) {

    }


    public void markAsBlocked(Member member) {

    }

    public void insertBookCopyToMember(BookCopy bookCopy, Member member) {

    }

    public void submitBookCopyFromMember(BookCopy bookCopy, Member member) {

    }

    public boolean isCopyAvailable(BookCopy bookCopy) {

    }

    public Results getBorrower(BookCopy bookCopy) {

    }

    public Results getBorrowedBooks(Member member) {

    }
}
