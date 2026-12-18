package library.manangement.system.tester;

import java.util.Date;
import java.util.List;

public class Tester {
    public List<BookCopy> searchBooksByBookName(String bookName) {

    }

    public List<BookCopy> searchBooksByAuthorNames(List<String> authorNames) {

    }

    public List<Member> searchMemberByMemberName(String memberName) {

    }

    public void addBook(String bookName, Date publicationDate,List<String> authors, String adminToken) {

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
