package library.manangement.system.tester;

import library.manangement.system.auth.UserAuthenticator;
import library.manangement.system.book.BookCopy;
import library.manangement.system.book.BookDetails;
import library.manangement.system.id.IDGenerator;
import library.manangement.system.searcher.*;

import java.util.Date;
import java.util.List;

public class Tester {
    public List<BookCopy> searchBooksByBookName(String bookName) {
        if(bookName == null) {
            throw new IllegalArgumentException("Book name can't be null");
        }

        BookSearcher bookSearcher = new NameBasedBookSearcher(bookName);
        return bookSearcher.search();
    }

    public List<BookCopy> searchBooksByAuthorNames(List<String> authorNames) {
        if(authorNames == null || authorNames.isEmpty()) {
            throw new IllegalArgumentException("Author names can't be null or empty");
        }

        BookSearcher bookSearcher = new AuthorBasedBookSearcher(authorNames);
        return bookSearcher.search();
    }

    public List<Member> searchMemberByMemberName(String memberName, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }

        NameBasedMemberSearcher memberSearcher = new NameBasedMemberSearcher(memberName);
        return memberSearcher.search();
    }

    public void addBook(String bookName, Date publicationDate, List<String> authors, String adminToken) {
        BookCopy bookCopy = new BookCopy(new BookDetails(bookName, publicationDate, authors), IDGenerator.getUniqueId());

    }

    public void deleteBook(int bookCopyId, String adminToken) {

    }

    public  void blockMember(int memberId, String adminToken) {

    }

    public void issueBook(int memberId, int bookCopyId, String adminToken) {

    }

    public void submitBook(int bookCopyId, int memberId, String adminToken) {

    }

    public Member getBorrowerOfBook(int bookCopyId, String adminToken) {

    }

    public List<BookCopy> getBooksBorrowedByMember(int memberId, String adminToken) {

    }
}
