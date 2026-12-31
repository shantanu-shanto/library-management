package library;

public class Magazine extends LibraryItem {
    public Magazine(String id, String title) {
        super(id, title);
    }

    @Override
    public int loanDays() {
        return 7;
    }
}
