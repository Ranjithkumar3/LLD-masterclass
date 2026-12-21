package library.manangement.system.book;

import java.util.Date;
import java.util.List;

public class BookDetails {
    private String bookName;
    private Date publicationDate;
    private List<String> authorNames;

    public BookDetails(String bookName, Date publicationDate, List<String> authorNames) {
        this.bookName = bookName;
        this.publicationDate = publicationDate;
        this.authorNames = authorNames;
    }
}
