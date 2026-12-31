package library;

import java.time.LocalDate;

public abstract class LibraryItem implements Borrowable {
    private final String id;
    private final String title;
    private Member holder;
    private LocalDate dueDate;

    protected LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    // Each kind of item decides its own loan period
    public abstract int loanDays();

    @Override
    public void borrow(Member member) {
        if (!isAvailable()) {
            throw new IllegalStateException(title + " is already out");
        }
        holder = member;
        dueDate = LocalDate.now().plusDays(loanDays());
    }

    @Override
    public void giveBack() {
        holder = null;
        dueDate = null;
    }

    @Override
    public boolean isAvailable() {
        return holder == null;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public Member getHolder() { return holder; }
    public LocalDate getDueDate() { return dueDate; }
}
