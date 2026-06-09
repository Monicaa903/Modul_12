public interface BookSearch {
    void searchByTitle(String title);
}

public interface LoanProcessor {
    void processLoan(String memberId, String bookId);
}

public interface FineCalculator {
    double calculateFine(int overdueDays);
}

public interface FineReceiptFormatter {
    void formatReceipt(double fineAmount);
}

public class BookSearchService implements BookSearch {
    @Override
    public void searchByTitle(String title) {
    }
}

public class BookLoanService implements LoanProcessor {
    @Override
    public void processLoan(String memberId, String bookId) {
    }
}

public class CustomFineCalculator implements FineCalculator {
    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays * 2000.0;
    }
}

public class TableFineReceiptFormatter implements FineReceiptFormatter {
    @Override
    public void formatReceipt(double fineAmount) {
    }
}

public class TextFineReceiptFormatter implements FineReceiptFormatter {
    @Override
    public void formatReceipt(double fineAmount) {
    }
}

public class LibraryManager {
    private final BookSearch bookSearch;
    private final LoanProcessor loanProcessor;
    private final FineCalculator fineCalculator;
    private final FineReceiptFormatter receiptFormatter;

    public LibraryManager(BookSearch bookSearch, LoanProcessor loanProcessor, FineCalculator fineCalculator, FineReceiptFormatter receiptFormatter) {
        this.bookSearch = bookSearch;
        this.loanProcessor = loanProcessor;
        this.fineCalculator = fineCalculator;
        this.receiptFormatter = receiptFormatter;
    }

    public void searchBookByTitle(String title) {
        bookSearch.searchByTitle(title);
    }

    public void processBookLoan(String memberId, String bookId) {
        loanProcessor.processLoan(memberId, bookId);
    }

    public void manageOverdueFine(int overdueDays) {
        double fine = fineCalculator.calculateFine(overdueDays);
        receiptFormatter.formatReceipt(fine);
    }
}
