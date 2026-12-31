package library;

public interface Borrowable {
    void borrow(Member member);
    void giveBack();
    boolean isAvailable();
}
