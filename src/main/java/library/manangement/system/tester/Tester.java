package library.manangement.system.tester;

import com.sun.tools.javac.util.StringUtils;
import library.manangement.system.auth.UserAuthenticator;
import library.manangement.system.book.BookCopy;
import library.manangement.system.book.BookDetails;
import library.manangement.system.dataaccessor.DBAccessor;
import library.manangement.system.id.IDGenerator;
import library.manangement.system.library.Library;
import library.manangement.system.searcher.*;

import java.lang.reflect.Member;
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

    public void addBook(String bookName, Date publicationDate, List<String> authors, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }
        BookCopy bookCopy = new BookCopy(new BookDetails(bookName, publicationDate, authors), IDGenerator.getUniqueId());
        Library library = new Library(dbAccessor);

        library.addBook(bookCopy);
    }

    public void deleteBook(int bookCopyId, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }

        List<BookCopy> bookCopies = new IdBasedBookSearcher(bookCopyId).search();
        if(bookCopies == null || bookCopies.size() == 0) {
            throw new RuntimeException("No book copies found with id");
        }

        Library library = new Library(dbAccessor);

        library.deleteBook(bookCopies.get(0));
    }

    public void blockMember(int memberId, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }

        List<Member> memberList = new IdBasedMemberSearcher(memberId).search();
        if(memberList == null || memberList.size() == 0) {
            throw new RuntimeException("No members found with id");
        }

        Library library = new Library(dbAccessor);

        library.blockMember(memberList.get(0));
    }

    public void issueBook(int memberId, int bookCopyId, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }

        List<BookCopy> bookCopies = new IdBasedBookSearcher(bookCopyId).search();
        if(bookCopies == null || bookCopies.size() == 0) {
            throw new IllegalStateException("No book copies found with id");
        }

        List<Member> memberList = new IdBasedMemberSearcher(memberId).search();
        if(memberList == null || memberList.size() == 0) {
            throw new RuntimeException("No members found with id");
        }

        Library library = new Library(dbAccessor);
        library.issueBook(bookCopies.get(0), memberList.get(0));
    }

    public void submitBook(int bookCopyId, int memberId, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }

        List<BookCopy> bookCopies = new IdBasedBookSearcher(bookCopyId).search();
        if(bookCopies == null || bookCopies.size() == 0) {
            throw new RuntimeException("No book copies found with id");
        }

        List<Member> memberList = new IdBasedMemberSearcher(memberId).search();
        if(memberList == null || memberList.size() == 0) {
            throw new RuntimeException("No members found with id");
        }

        Library library = new Library(dbAccessor);
        library.submitBook(bookCopies.get(0), memberList.get(0));
    }

    public Member getBorrowerOfBook(int bookCopyId, String adminToken) throws IllegalAccessException {
        if(!UserAuthenticator.isAdmin(adminToken)) {
            throw new IllegalAccessException("Operation forbidden");
        }

        List<BookCopy> bookCopies = new IdBasedBookSearcher(bookCopyId).search();
        if(bookCopies == null || bookCopies.size() == 0) {
            throw new IllegalStateException("No book copies found with id");
        }

        Library library = new Library(dbAccessor);
        return library.getBorrowerOfBook(bookCopies.get(0));
    }

    public List<BookCopy> getBooksBorrowedByMember(int memberId, String adminToken) {

    }
}
