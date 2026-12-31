package library;

import java.util.HashMap;
import java.util.Map;

public class Library {
    private static final int LOAN_LIMIT = 3;
    private final Map<String, LibraryItem> items = new HashMap<>();

    public void add(LibraryItem item) {
        if (items.putIfAbsent(item.getId(), item) != null) {
            throw new IllegalArgumentException("Duplicate id: " + item.getId());
        }
    }

    public void lend(String itemId, Member member) {
        long held = items.values().stream()
                .filter(item -> item.getHolder() == member)
                .count();
        if (held >= LOAN_LIMIT) {
            throw new IllegalStateException(member.getName() + " has reached the loan limit");
        }
        find(itemId).borrow(member);
    }

    public void takeBack(String itemId, Member member) {
        LibraryItem item = find(itemId);
        if (item.getHolder() != member) {
            throw new IllegalStateException(member.getName() + " does not have this item");
        }
        item.giveBack();
    }

    public LibraryItem find(String itemId) {
        LibraryItem item = items.get(itemId);
        if (item == null) {
            throw new IllegalArgumentException("No item with id: " + itemId);
        }
        return item;
    }
}
